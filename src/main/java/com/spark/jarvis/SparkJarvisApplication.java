package com.spark.jarvis;

import com.spark.jarvis.ai.AdvancedAIEngine;
import com.spark.jarvis.ai.KnowledgeBase;
import com.spark.jarvis.ai.PersonalityEngine;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.io.IOException;

/**
 * Main Application Class for SPARK Jarvis Desktop AI Assistant
 * Features voice input, real-time web search, and Alexa-like intelligence
 */
public class SparkJarvisApplication extends JFrame {
    private static final Logger LOGGER = Logger.getLogger(SparkJarvisApplication.class.getName());
    
    private AdvancedAIEngine aiEngine;
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton voiceButton;
    private JButton stopVoiceButton;
    private JLabel statusLabel;
    private ExecutorService executorService;
    private boolean isListening = false;
    
    public SparkJarvisApplication() {
        initializeComponents();
        setupLayout();
        initializeAI();
        
        LOGGER.info("SPARK Jarvis Application with Voice Input initialized successfully");
    }
    
    private void initializeComponents() {
        setTitle("SPARK Jarvis - Voice & Text AI Assistant with Real-time Web Search");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        // Create components
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        chatArea.setBackground(new Color(40, 40, 40));
        chatArea.setForeground(Color.WHITE);
        chatArea.setMargin(new Insets(10, 10, 10, 10));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        
        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputField.setBackground(new Color(60, 60, 60));
        inputField.setForeground(Color.WHITE);
        inputField.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        
        sendButton = new JButton("💬 Send");
        sendButton.setBackground(new Color(0, 120, 215));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorderPainted(false);
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        voiceButton = new JButton("🎤 Start Voice");
        voiceButton.setBackground(new Color(76, 175, 80));
        voiceButton.setForeground(Color.WHITE);
        voiceButton.setFocusPainted(false);
        voiceButton.setBorderPainted(false);
        voiceButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        stopVoiceButton = new JButton("🛑 Stop Voice");
        stopVoiceButton.setBackground(new Color(244, 67, 54));
        stopVoiceButton.setForeground(Color.WHITE);
        stopVoiceButton.setFocusPainted(false);
        stopVoiceButton.setBorderPainted(false);
        stopVoiceButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        stopVoiceButton.setEnabled(false);
        
        statusLabel = new JLabel("Ready - Type or speak your question for real-time web search");
        statusLabel.setForeground(new Color(100, 200, 100));
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        
        executorService = Executors.newFixedThreadPool(3);
        
        setupEventHandlers();
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Chat area with scroll
        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 70)), 
            "Conversation with JARVIS - Voice & Text with Real-time Web Search",
            0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE));
        scrollPane.setBackground(new Color(50, 50, 50));
        add(scrollPane, BorderLayout.CENTER);
        
        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        inputPanel.setBackground(new Color(50, 50, 50));
        
        // Text input section
        JPanel textInputPanel = new JPanel(new BorderLayout());
        textInputPanel.setBackground(new Color(50, 50, 50));
        textInputPanel.add(inputField, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setBackground(new Color(50, 50, 50));
        buttonPanel.add(sendButton);
        buttonPanel.add(voiceButton);
        buttonPanel.add(stopVoiceButton);
        
        textInputPanel.add(buttonPanel, BorderLayout.EAST);
        inputPanel.add(textInputPanel, BorderLayout.CENTER);
        
        // Status panel
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBackground(new Color(50, 50, 50));
        statusPanel.add(statusLabel);
        inputPanel.add(statusPanel, BorderLayout.SOUTH);
        
        add(inputPanel, BorderLayout.SOUTH);
        
        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 30, 30));
        JLabel headerLabel = new JLabel("🤖 SPARK Jarvis - Voice & Text AI with Real-time Web Search");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);
    }
    
    private void setupEventHandlers() {
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });
        
        inputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });
        
        voiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startVoiceInput();
            }
        });
        
        stopVoiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopVoiceInput();
            }
        });
    }
    
    private void initializeAI() {
        try {
            aiEngine = new AdvancedAIEngine();
            
            // Show welcome message
            executorService.submit(() -> {
                try {
                    AdvancedAIEngine.AdvancedAIResponse welcome = 
                        aiEngine.processAdvancedQuery("", true).get();
                    
                    SwingUtilities.invokeLater(() -> {
                        appendToChat("🤖 JARVIS: " + welcome.getText());
                        appendToChat("\n💡 TIP: You can type your question OR click 'Start Voice' to speak!");
                        updateStatus("Ready - Voice and text input available with real-time web search");
                    });
                } catch (Exception e) {
                    SwingUtilities.invokeLater(() -> {
                        appendToChat("🤖 JARVIS: Good day, Sir! I'm JARVIS with voice input and real-time web search. Ask me anything!");
                        appendToChat("\n💡 TIP: Use voice or text - I'll search the web for current answers!");
                    });
                }
            });
            
        } catch (Exception e) {
            LOGGER.severe("Failed to initialize AI Engine: " + e.getMessage());
            appendToChat("⚠️ AI Engine initialization failed. Voice and text input available with limited functionality.");
        }
    }
    
    private void startVoiceInput() {
        if (isListening) return;
        
        isListening = true;
        voiceButton.setEnabled(false);
        stopVoiceButton.setEnabled(true);
        updateStatus("🎤 Listening... Speak your question for real-time web search");
        
        // Start voice recognition in background
        executorService.submit(() -> {
            try {
                String voiceInput = captureVoiceInput();
                
                SwingUtilities.invokeLater(() -> {
                    if (!voiceInput.isEmpty() && !voiceInput.equals("Error")) {
                        inputField.setText(voiceInput);
                        appendToChat("🎤 Voice Input: " + voiceInput);
                        
                        // Automatically process the voice input
                        sendMessage();
                    } else if (voiceInput.equals("Error")) {
                        appendToChat("❌ Voice recognition failed. Please try again or use text input.");
                        updateStatus("Voice recognition error - Try text input or restart voice");
                    } else {
                        updateStatus("No voice detected - Try speaking again");
                    }
                    
                    stopVoiceInput();
                });
                
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    appendToChat("❌ Voice input error: " + e.getMessage());
                    updateStatus("Voice input failed - Text input available");
                    stopVoiceInput();
                });
            }
        });
    }
    
    private void stopVoiceInput() {
        isListening = false;
        voiceButton.setEnabled(true);
        stopVoiceButton.setEnabled(false);
        updateStatus("Ready - Type or speak your question for real-time web search");
    }
    
    private String captureVoiceInput() {
        try {
            updateStatus("🎤 Voice recognition active - Please speak clearly...");
            
            // Enhanced Windows Speech Recognition via PowerShell with better settings
            ProcessBuilder pb = new ProcessBuilder(
                "powershell.exe", 
                "-ExecutionPolicy", "Bypass",
                "-Command",
                "try { " +
                "Add-Type -AssemblyName System.Speech; " +
                "$recognizer = New-Object System.Speech.Recognition.SpeechRecognitionEngine([System.Globalization.CultureInfo]::GetCultureInfo('en-US')); " +
                "$recognizer.SetInputToDefaultAudioDevice(); " +
                "$grammar = New-Object System.Speech.Recognition.DictationGrammar; " +
                "$recognizer.LoadGrammar($grammar); " +
                "$recognizer.BabbleTimeout = (New-TimeSpan -Seconds 2); " +
                "$recognizer.InitialSilenceTimeout = (New-TimeSpan -Seconds 3); " +
                "$recognizer.EndSilenceTimeout = (New-TimeSpan -Seconds 1); " +
                "$recognizer.EndSilenceTimeoutAmbiguous = (New-TimeSpan -Seconds 1); " +
                "Write-Host 'Listening for speech...'; " +
                "$result = $recognizer.Recognize(); " +
                "if ($result -and $result.Text -and $result.Text.Length -gt 0) { " +
                "    Write-Host 'Recognized:' $result.Text; " +
                "    $result.Text " +
                "} else { " +
                "    Write-Host 'No clear speech detected'; " +
                "    'NO_SPEECH' " +
                "} " +
                "$recognizer.Dispose(); " +
                "} catch { " +
                "Write-Host 'Error:' $_.Exception.Message; " +
                "'ERROR' " +
                "}"
            );
            
            pb.redirectErrorStream(true);
            Process process = pb.start();
            
            // Read the output with timeout
            java.io.BufferedReader reader = new java.io.BufferedReader(
                new java.io.InputStreamReader(process.getInputStream())
            );
            
            StringBuilder output = new StringBuilder();
            String line;
            long startTime = System.currentTimeMillis();
            long timeout = 10000; // 10 seconds timeout
            
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
                LOGGER.info("Voice recognition output: " + line);
                
                // Check for timeout
                if (System.currentTimeMillis() - startTime > timeout) {
                    process.destroyForcibly();
                    return "";
                }
            }
            
            int exitCode = process.waitFor();
            String result = output.toString().trim();
            
            // Extract the actual recognized text
            if (result.contains("Recognized:")) {
                String[] lines = result.split("\n");
                for (String resultLine : lines) {
                    if (resultLine.startsWith("Recognized:")) {
                        String recognizedText = resultLine.substring("Recognized:".length()).trim();
                        if (!recognizedText.isEmpty()) {
                            LOGGER.info("Voice input successfully captured: " + recognizedText);
                            return recognizedText;
                        }
                    }
                }
            }
            
            // Check if there's direct text output (fallback)
            String[] lines = result.split("\n");
            for (String resultLine : lines) {
                resultLine = resultLine.trim();
                if (!resultLine.isEmpty() && 
                    !resultLine.contains("Listening") && 
                    !resultLine.contains("No clear speech") &&
                    !resultLine.contains("ERROR") &&
                    !resultLine.contains("Exception") &&
                    resultLine.length() > 2) {
                    LOGGER.info("Voice input captured (fallback): " + resultLine);
                    return resultLine;
                }
            }
            
            if (result.contains("No clear speech") || result.contains("NO_SPEECH")) {
                LOGGER.warning("No clear speech detected");
                return "";
            }
            
            if (result.contains("ERROR") || result.contains("Exception")) {
                LOGGER.severe("Voice recognition error: " + result);
                return "Error";
            }
            
            LOGGER.warning("Voice recognition unclear result: " + result);
            return "";
            
        } catch (Exception e) {
            LOGGER.severe("Voice capture failed: " + e.getMessage());
            return "Error";
        }
    }
    
    private void sendMessage() {
        String message = inputField.getText().trim();
        if (message.isEmpty()) return;
        
        // Show user message
        appendToChat("👤 You: " + message);
        inputField.setText("");
        
        // Update status to show web search is happening
        updateStatus("🔍 Searching the web for current information...");
        
        // Disable send button while processing
        sendButton.setEnabled(false);
        sendButton.setText("🔍 Searching...");
        
        // Process with AI (with real-time web search)
        executorService.submit(() -> {
            try {
                if (aiEngine != null) {
                    AdvancedAIEngine.AdvancedAIResponse response = 
                        aiEngine.processAdvancedQuery(message, false).get();
                    
                    SwingUtilities.invokeLater(() -> {
                        appendToChat("🤖 JARVIS: " + response.getText());
                        
                        // Show search source indicator
                        if (response.isOnlineResponse()) {
                            updateStatus("✅ Real-time web search completed - Ready for next question");
                        } else {
                            updateStatus("📚 Knowledge base response - Ready for next question");
                        }
                        
                        resetSendButton();
                    });
                } else {
                    // Fallback response
                    SwingUtilities.invokeLater(() -> {
                        appendToChat("🤖 JARVIS: I apologize, Sir, but my AI systems are currently offline. Please try restarting the application.");
                        updateStatus("AI offline - Please restart application");
                        resetSendButton();
                    });
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    appendToChat("🤖 JARVIS: I encountered an error processing your request, Sir. Please try again.");
                    updateStatus("Processing error - Ready to try again");
                    resetSendButton();
                });
            }
        });
    }
    
    private void resetSendButton() {
        sendButton.setEnabled(true);
        sendButton.setText("💬 Send");
    }
    
    private void updateStatus(String status) {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText(status);
        });
    }
    
    private void appendToChat(String message) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(message + "\n\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }
    
    public static void main(String[] args) {
        // Set look and feel (using default)
        
        // Create and show application
        SwingUtilities.invokeLater(() -> {
            try {
                SparkJarvisApplication app = new SparkJarvisApplication();
                app.setVisible(true);
                
                System.out.println("================================================================");
                System.out.println("🤖 SPARK Jarvis AI Assistant with Voice Input Started! 🤖");
                System.out.println("================================================================");
                System.out.println("Features:");
                System.out.println("✅ Voice Input Recognition");
                System.out.println("✅ Text Input Support");
                System.out.println("✅ Real-time Web Search");
                System.out.println("✅ Google-like Intelligence");
                System.out.println("✅ Multiple API Sources");
                System.out.println("✅ Current Data & Facts");
                System.out.println("✅ English & Telugu Support");
                System.out.println("================================================================");
                System.out.println("💡 Usage:");
                System.out.println("• Type your question OR click 'Start Voice' to speak");
                System.out.println("• Ask anything - JARVIS will search the web for answers");
                System.out.println("• Examples: 'GDP of Brazil', 'Latest AI news', 'Weather in Tokyo'");
                System.out.println("================================================================");
                
            } catch (Exception e) {
                System.err.println("Failed to start SPARK Jarvis: " + e.getMessage());
                e.printStackTrace();
                
                // Show error dialog
                JOptionPane.showMessageDialog(null, 
                    "Failed to start SPARK Jarvis AI:\n" + e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
} 