package com.spark.jarvis;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.spark.jarvis.adapter.ChatAdapter;
import com.spark.jarvis.databinding.ActivityMainBinding;
import com.spark.jarvis.model.ChatMessage;
import com.spark.jarvis.model.VoiceType;
import com.spark.jarvis.service.AdvancedAIService;
import com.spark.jarvis.service.VoiceService;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Main Activity for SPARK Jarvis Android App
 * Handles chat interface, voice recognition, and AI interactions
 */
public class MainActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private static final int REQUEST_RECORD_AUDIO_PERMISSION = 200;
    private static final int REQUEST_SPEECH_RECOGNIZER = 300;

    private ActivityMainBinding binding;
    private ChatAdapter chatAdapter;
    private List<ChatMessage> messages;
    private AdvancedAIService aiService;
    private VoiceService voiceService;
    private TextToSpeech textToSpeech;
    private SpeechRecognizer speechRecognizer;
    private Intent recognizerIntent;
    
    private boolean isListening = false;
    private boolean isSpeaking = false;
    private VoiceType selectedVoiceType = VoiceType.MALE;
    
    private Handler timeHandler = new Handler(Looper.getMainLooper());
    private Runnable timeUpdateRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initializeServices();
        setupUI();
        setupEventHandlers();
        startTimeUpdater();
        
        // Auto-generate welcome message with advanced AI capabilities
        generateWelcomeMessage();
    }

    private void initializeServices() {
        // Initialize Advanced AI Service
        aiService = new AdvancedAIService(this);
        
        // Initialize Voice Service
        voiceService = new VoiceService(this);
        
        // Initialize Text-to-Speech
        textToSpeech = new TextToSpeech(this, this);
        
        // Initialize Speech Recognizer
        if (SpeechRecognizer.isRecognitionAvailable(this)) {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
            setupSpeechRecognizer();
        }
    }

    private void setupUI() {
        // Setup RecyclerView for chat
        messages = new ArrayList<>();
        chatAdapter = new ChatAdapter(messages);
        binding.chatRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.chatRecyclerView.setAdapter(chatAdapter);

        // Setup voice type spinner
        VoiceType[] voiceTypes = VoiceType.values();
        ArrayAdapter<VoiceType> voiceAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, voiceTypes);
        voiceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.voiceTypeSpinner.setAdapter(voiceAdapter);
    }

    private void setupEventHandlers() {
        // Send button click
        binding.sendButton.setOnClickListener(v -> sendMessage());

        // Enter key in message field
        binding.messageEditText.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendMessage();
                return true;
            }
            return false;
        });

        // Voice button click
        binding.voiceButton.setOnClickListener(v -> toggleVoiceListening());

        // Settings button click
        binding.settingsButton.setOnClickListener(v -> showSettingsDialog());

        // Voice type selection
        binding.voiceTypeSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                selectedVoiceType = VoiceType.values()[position];
                updateStatus(getString(R.string.voice_changed, selectedVoiceType.getDisplayName()));
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void sendMessage() {
        String message = binding.messageEditText.getText().toString().trim();
        if (message.isEmpty()) {
            return;
        }

        // Clear input field
        binding.messageEditText.setText("");

        // Add user message to chat
        addMessage(new ChatMessage(message, ChatMessage.MessageType.USER, getCurrentTime()));

        // Update status
        updateStatus(getString(R.string.processing));

        // Process message with AI
        aiService.processAdvancedMessage(message, new AdvancedAIService.AdvancedAICallback() {
            @Override
            public void onResponse(String response) {
                runOnUiThread(() -> {
                    addMessage(new ChatMessage(response, ChatMessage.MessageType.JARVIS, getCurrentTime()));
                    updateStatus(getString(R.string.ready));
                    speakText(response);
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    addMessage(new ChatMessage(getString(R.string.error_occurred) + ": " + error, 
                        ChatMessage.MessageType.JARVIS, getCurrentTime()));
                    updateStatus(getString(R.string.error_occurred));
                });
            }
        });
    }

    private void toggleVoiceListening() {
        if (isListening) {
            stopVoiceListening();
        } else {
            startVoiceListening();
        }
    }

    private void startVoiceListening() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) 
            != PackageManager.PERMISSION_GRANTED) {
            requestMicrophonePermission();
            return;
        }

        if (speechRecognizer == null) {
            Toast.makeText(this, R.string.voice_error, Toast.LENGTH_SHORT).show();
            return;
        }

        isListening = true;
        binding.voiceButton.setText("🛑");
        binding.voiceButton.setBackgroundTintList(
            ContextCompat.getColorStateList(this, R.color.button_danger));
        updateStatus(getString(R.string.listening));

        speechRecognizer.startListening(recognizerIntent);
    }

    private void stopVoiceListening() {
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
        
        isListening = false;
        binding.voiceButton.setText("🎤");
        binding.voiceButton.setBackgroundTintList(
            ContextCompat.getColorStateList(this, R.color.button_secondary));
        updateStatus(getString(R.string.voice_stopped));
    }

    private void requestMicrophonePermission() {
        new MaterialAlertDialogBuilder(this)
            .setTitle(R.string.microphone_permission_title)
            .setMessage(R.string.microphone_permission_message)
            .setPositiveButton(R.string.allow, (dialog, which) -> {
                ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    REQUEST_RECORD_AUDIO_PERMISSION);
            })
            .setNegativeButton(R.string.deny, (dialog, which) -> {
                Toast.makeText(this, R.string.permission_denied, Toast.LENGTH_LONG).show();
            })
            .show();
    }

    private void setupSpeechRecognizer() {
        recognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
        recognizerIntent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...");

        speechRecognizer.setRecognitionListener(new android.speech.RecognitionListener() {
            @Override
            public void onReadyForSpeech(Bundle params) {}

            @Override
            public void onBeginningOfSpeech() {}

            @Override
            public void onRmsChanged(float rmsdB) {}

            @Override
            public void onBufferReceived(byte[] buffer) {}

            @Override
            public void onEndOfSpeech() {}

            @Override
            public void onError(int error) {
                runOnUiThread(() -> {
                    stopVoiceListening();
                    Toast.makeText(MainActivity.this, R.string.voice_error, Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onResults(Bundle results) {
                runOnUiThread(() -> {
                    stopVoiceListening();
                    ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                    if (matches != null && !matches.isEmpty()) {
                        String recognizedText = matches.get(0);
                        binding.messageEditText.setText(recognizedText);
                        sendMessage();
                    }
                });
            }

            @Override
            public void onPartialResults(Bundle partialResults) {}

            @Override
            public void onEvent(int eventType, Bundle params) {}
        });
    }

    private void speakText(String text) {
        if (textToSpeech != null && !isSpeaking) {
            isSpeaking = true;
            
            // Set voice based on selected type
            if (selectedVoiceType == VoiceType.FEMALE) {
                textToSpeech.setPitch(1.2f);
            } else {
                textToSpeech.setPitch(0.8f);
            }
            
            textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jarvis_speech");
        }
    }

    private void addMessage(ChatMessage message) {
        messages.add(message);
        chatAdapter.notifyItemInserted(messages.size() - 1);
        binding.chatRecyclerView.scrollToPosition(messages.size() - 1);
    }



    private void showSettingsDialog() {
        new MaterialAlertDialogBuilder(this)
            .setTitle(R.string.settings_title)
            .setMessage("Settings panel - Coming soon!")
            .setPositiveButton("OK", null)
            .show();
    }

    private String getTimeOfDay() {
        int hour = new Date().getHours();
        if (hour < 12) {
            return getString(R.string.morning);
        } else if (hour < 17) {
            return getString(R.string.afternoon);
        } else {
            return getString(R.string.evening);
        }
    }

    private String getCurrentTime() {
        return new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
    }

    private void updateStatus(String status) {
        binding.statusText.setText(status);
        
        // Color coding for different status types
        if (status.toLowerCase().contains("error")) {
            binding.statusText.setTextColor(ContextCompat.getColor(this, R.color.danger_color));
        } else if (status.toLowerCase().contains("listening") || status.toLowerCase().contains("processing")) {
            binding.statusText.setTextColor(ContextCompat.getColor(this, R.color.warning_color));
        } else {
            binding.statusText.setTextColor(ContextCompat.getColor(this, R.color.success_color));
        }
    }

    private void startTimeUpdater() {
        timeUpdateRunnable = new Runnable() {
            @Override
            public void run() {
                String currentTime = new SimpleDateFormat("MMM dd, yyyy • HH:mm:ss", Locale.getDefault())
                    .format(new Date());
                binding.timeText.setText(currentTime);
                timeHandler.postDelayed(this, 1000);
            }
        };
        timeHandler.post(timeUpdateRunnable);
    }

    private void generateWelcomeMessage() {
        aiService.generateWelcomeMessage(new AdvancedAIService.AdvancedAICallback() {
            @Override
            public void onResponse(String response) {
                runOnUiThread(() -> {
                    addMessage(new ChatMessage(response, ChatMessage.MessageType.JARVIS, getCurrentTime()));
                    updateStatus("Advanced AI Ready - Ask me anything!");
                    speakText("Hello Sir! I'm JARVIS, your advanced AI assistant. How may I help you today?");
                });
            }
            
            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    addMessage(new ChatMessage("Hello! I'm JARVIS, your advanced AI assistant. How may I help you today?", 
                        ChatMessage.MessageType.JARVIS, getCurrentTime()));
                    updateStatus("Advanced AI Ready");
                });
            }
        });
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = textToSpeech.setLanguage(Locale.getDefault());
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(this, "Language not supported", Toast.LENGTH_SHORT).show();
            }
            
            textToSpeech.setOnUtteranceProgressListener(new android.speech.tts.UtteranceProgressListener() {
                @Override
                public void onStart(String utteranceId) {}

                @Override
                public void onDone(String utteranceId) {
                    isSpeaking = false;
                }

                @Override
                public void onError(String utteranceId) {
                    isSpeaking = false;
                }
            });
        } else {
            Toast.makeText(this, R.string.speech_error, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, 
                                         @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        
        if (requestCode == REQUEST_RECORD_AUDIO_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startVoiceListening();
            } else {
                Toast.makeText(this, R.string.permission_denied, Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
        
        if (timeHandler != null && timeUpdateRunnable != null) {
            timeHandler.removeCallbacks(timeUpdateRunnable);
        }
        
        if (aiService != null) {
            aiService.shutdown();
        }
    }
} 