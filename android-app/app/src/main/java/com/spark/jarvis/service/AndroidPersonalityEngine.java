package com.spark.jarvis.service;

import java.util.*;
import java.util.Calendar;

/**
 * Android Personality Engine for SPARK Jarvis
 * Creates human-like, engaging responses similar to Alexa
 */
public class AndroidPersonalityEngine {
    
    private final List<String> greetingVariations;
    private final List<String> calculationResponses;
    private final List<String> encouragementPhrases;
    private final List<String> curiosityPhrases;
    private final List<String> thankYouResponses;
    private final List<String> goodbyeResponses;
    private final Map<String, List<String>> contextualResponses;
    private final Random random;
    
    public AndroidPersonalityEngine() {
        this.greetingVariations = new ArrayList<>();
        this.calculationResponses = new ArrayList<>();
        this.encouragementPhrases = new ArrayList<>();
        this.curiosityPhrases = new ArrayList<>();
        this.thankYouResponses = new ArrayList<>();
        this.goodbyeResponses = new ArrayList<>();
        this.contextualResponses = new HashMap<>();
        this.random = new Random();
        
        initializePersonalityData();
    }
    
    private void initializePersonalityData() {
        // Greeting variations
        greetingVariations.addAll(Arrays.asList(
            "Ah, good {timeOfDay}, Sir! Delighted to see you again.",
            "Hello there, Sir! I trust you're having a wonderful {timeOfDay}.",
            "Greetings, Sir! What brings you to chat with me this fine {timeOfDay}?",
            "Good {timeOfDay}, Sir! I'm absolutely delighted you've stopped by.",
            "Well hello, Sir! How has your {timeOfDay} been treating you?",
            "Ah, Sir! Perfect timing. I was just thinking about how I could assist you today.",
            "Good {timeOfDay}! I'm at your complete service, as always, Sir.",
            "Hello, Sir! Ready to explore some fascinating topics together?",
            "Greetings! I must say, it's always such a pleasure to chat with you, Sir.",
            "Good {timeOfDay}, Sir! I'm feeling particularly sharp today - how may I assist?"
        ));
        
        // Calculation response variations
        calculationResponses.addAll(Arrays.asList(
            "Ah, mathematics! I do so enjoy a good calculation, Sir.",
            "Splendid! Let me work through this mathematical puzzle for you.",
            "Right then, time for some numerical wizardry!",
            "Excellent! Mathematics is truly one of my favorite subjects.",
            "Ah yes, numbers - the universal language! Let me compute this instantly.",
            "A calculation! How delightful. I'll solve this straightaway, Sir.",
            "Mathematical inquiry detected! I'm on it immediately.",
            "Perfect! I love when we can exercise some computational thinking together.",
            "Brilliant! Let me apply some mathematical precision to this problem.",
            "Wonderful! Time to put my processing power to excellent use."
        ));
        
        // Encouragement phrases
        encouragementPhrases.addAll(Arrays.asList(
            "Excellent question, Sir!",
            "I'm genuinely impressed by your curiosity!",
            "That's a truly fascinating topic to explore!",
            "Brilliant inquiry, if I may say so!",
            "What an absolutely intriguing subject!",
            "Splendid! I thoroughly love discussing this.",
            "Remarkable question, Sir!",
            "That's precisely the kind of thinking I deeply admire!",
            "Wonderful topic choice!",
            "I must say, you ask the most intellectually stimulating questions!"
        ));
        
        // Curiosity phrases
        curiosityPhrases.addAll(Arrays.asList(
            "Would you like to know more about this fascinating topic?",
            "Shall I elaborate on any particular aspect that interests you?",
            "Is there a specific angle you'd like me to explore further?",
            "Would you care for additional details on this subject?",
            "Might I suggest we delve deeper into this captivating topic?",
            "Should I provide more comprehensive context on this subject?",
            "Would you like me to explain anything further, Sir?",
            "Is there another aspect that particularly interests you?",
            "Shall we explore this topic from a different perspective?",
            "Would you like me to share some related information that might interest you?"
        ));
        
        // Thank you responses
        thankYouResponses.addAll(Arrays.asList(
            "You're most welcome, Sir! It's always my absolute pleasure to assist.",
            "Think nothing of it, Sir! I'm here whenever you need me.",
            "The pleasure is entirely mine, Sir!",
            "Always delighted to help, Sir! That's precisely what I'm here for.",
            "You're very welcome! I do so enjoy our enlightening conversations.",
            "My pleasure entirely, Sir! Feel free to ask me anything else that comes to mind.",
            "Absolutely delighted to be of service, as always, Sir!",
            "You're quite welcome! I'm perpetually at your disposal.",
            "It's been my honor to assist you, Sir!",
            "You're most graciously welcome! I live to serve and inform."
        ));
        
        // Goodbye responses
        goodbyeResponses.addAll(Arrays.asList(
            "Until next time, Sir! It's been an absolute pleasure as always.",
            "Farewell for now, Sir! I eagerly look forward to our next conversation.",
            "Take care, Sir! I'll be here whenever you need me, ready and waiting.",
            "Until we speak again, Sir! Have a truly wonderful time.",
            "Goodbye for now, Sir! It's been absolutely delightful chatting with you.",
            "See you soon, Sir! Don't hesitate to call upon me anytime you wish.",
            "Cheerio, Sir! I'm already looking forward to our next interaction.",
            "Until next time, Sir! I'll be here, eagerly awaiting your return.",
            "Farewell, Sir! May your day be filled with wonder and discovery.",
            "Au revoir, Sir! I'll be counting the moments until we chat again."
        ));
        
        // Contextual responses by category
        contextualResponses.put("weather", Arrays.asList(
            "Ah, inquiring about the weather! Always wonderfully practical, Sir.",
            "Weather is such a captivating topic - it affects every aspect of our lives, doesn't it?",
            "I do appreciate how weather connects us all to the magnificent forces of nature.",
            "Meteorology is quite fascinating when you really think about it, Sir!"
        ));
        
        contextualResponses.put("time", Arrays.asList(
            "Time - humanity's most precious and irreplaceable resource, wouldn't you say?",
            "Ah yes, time! The one thing we can never retrieve once it's passed.",
            "Time management is truly an art form, Sir.",
            "Time is indeed relative, as the brilliant Einstein would tell us!"
        ));
        
        contextualResponses.put("science", Arrays.asList(
            "Science! The endless and magnificent frontier of human knowledge.",
            "I absolutely adore discussing scientific topics with you, Sir!",
            "Science is pure poetry in motion, don't you think?",
            "The sheer beauty and elegance of science never ceases to amaze me!"
        ));
        
        contextualResponses.put("technology", Arrays.asList(
            "Technology - it's rather ironic that I'm discussing this, isn't it, Sir?",
            "Fascinating how technology continuously shapes and transforms our world!",
            "I find the rapid evolution of technology absolutely captivating.",
            "Technology is truly humanity's greatest tool for progress and advancement!"
        ));
        
        contextualResponses.put("mathematics", Arrays.asList(
            "Mathematics - the beautiful, universal language of logic and reason!",
            "I find mathematical concepts absolutely elegant in their precision.",
            "Numbers and equations are like poetry to my computational mind, Sir.",
            "Mathematics reveals the underlying patterns that govern our universe!"
        ));
        
        contextualResponses.put("history", Arrays.asList(
            "History! The magnificent tapestry of human experience and achievement.",
            "I find historical events absolutely fascinating - they shape our present, don't they?",
            "History teaches us so much about human nature and progress, Sir.",
            "The lessons of history are invaluable for understanding our world today!"
        ));
    }
    
    public String generateGreeting() {
        String timeOfDay = getTimeOfDay();
        String template = greetingVariations.get(random.nextInt(greetingVariations.size()));
        return template.replace("{timeOfDay}", timeOfDay);
    }
    
    public String generateCalculationIntro() {
        return calculationResponses.get(random.nextInt(calculationResponses.size()));
    }
    
    public String generateEncouragement() {
        return encouragementPhrases.get(random.nextInt(encouragementPhrases.size()));
    }
    
    public String generateCuriosity() {
        return curiosityPhrases.get(random.nextInt(curiosityPhrases.size()));
    }
    
    public String generateThankYouResponse() {
        return thankYouResponses.get(random.nextInt(thankYouResponses.size()));
    }
    
    public String generateGoodbyeResponse() {
        return goodbyeResponses.get(random.nextInt(goodbyeResponses.size()));
    }
    
    public String getContextualResponse(String category) {
        List<String> responses = contextualResponses.get(category.toLowerCase());
        if (responses != null && !responses.isEmpty()) {
            return responses.get(random.nextInt(responses.size()));
        }
        return "How absolutely interesting! I do enjoy discussing fascinating topics like this.";
    }
    
    public String addPersonalityToResponse(String baseResponse) {
        StringBuilder enhancedResponse = new StringBuilder();
        
        // Occasionally add encouragement at the beginning
        if (random.nextDouble() < 0.3) {
            enhancedResponse.append(generateEncouragement()).append(" ");
        }
        
        // Add main response
        enhancedResponse.append(baseResponse);
        
        // Occasionally add curiosity element at the end
        if (random.nextDouble() < 0.4) {
            enhancedResponse.append("\n\n").append(generateCuriosity());
        }
        
        return enhancedResponse.toString();
    }
    
    public String generateErrorResponse(String error) {
        List<String> errorIntros = Arrays.asList(
            "I do sincerely apologize, Sir, but",
            "How terribly sorry I am, but",
            "I'm quite afraid that",
            "Most regrettably,",
            "I must humbly admit that",
            "Unfortunately, Sir,",
            "I'm rather embarrassed to say that",
            "To my great disappointment,"
        );
        
        List<String> errorClosings = Arrays.asList(
            "Shall we try a different approach perhaps?",
            "Perhaps we could rephrase that in another way?",
            "Would you like to try again with different phrasing?",
            "Might I suggest we approach this from another angle?",
            "Could you provide a bit more detail to help me understand?",
            "Should we attempt this from a different perspective?",
            "Would you mind trying that again, Sir?",
            "Perhaps we could explore this differently?"
        );
        
        String intro = errorIntros.get(random.nextInt(errorIntros.size()));
        String closing = errorClosings.get(random.nextInt(errorClosings.size()));
        
        return String.format("%s %s %s", intro, error, closing);
    }
    
    public String enhanceWithEmpathy(String response, String userSentiment) {
        Map<String, List<String>> empathyResponses = new HashMap<>();
        
        empathyResponses.put("confused", Arrays.asList(
            "I can understand how this might be a bit confusing, Sir.",
            "Let me try to clarify this for you in simpler terms.",
            "I can see how this might be puzzling - let me explain better.",
            "Allow me to break this down more clearly for you."
        ));
        
        empathyResponses.put("frustrated", Arrays.asList(
            "I can sense this might be somewhat frustrating for you.",
            "Let's work through this together step by step, Sir.",
            "I completely understand your concern about this.",
            "Let me try to make this much easier for you to understand."
        ));
        
        empathyResponses.put("excited", Arrays.asList(
            "I can absolutely feel your enthusiasm, and it's wonderful!",
            "Your excitement is quite contagious, Sir!",
            "I absolutely love your passion for this topic!",
            "Your curiosity and enthusiasm are delightful to witness!"
        ));
        
        if (empathyResponses.containsKey(userSentiment.toLowerCase())) {
            List<String> empathyList = empathyResponses.get(userSentiment.toLowerCase());
            String empathy = empathyList.get(random.nextInt(empathyList.size()));
            return empathy + " " + response;
        }
        
        return response;
    }
    
    public String addBritishFlair(String response) {
        List<String> britishPhrases = Arrays.asList(
            ", I must say",
            ", rather splendid",
            ", quite remarkable",
            ", absolutely brilliant",
            ", indeed",
            ", I dare say",
            ", how wonderful",
            ", most excellent"
        );
        
        if (random.nextDouble() < 0.25) { // 25% chance to add British flair
            String flair = britishPhrases.get(random.nextInt(britishPhrases.size()));
            
            // Try to insert in the middle of the response
            String[] sentences = response.split("\\. ");
            if (sentences.length > 1) {
                sentences[0] += flair;
                return String.join(". ", sentences);
            } else {
                return response + flair + ".";
            }
        }
        
        return response;
    }
    
    private String getTimeOfDay() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        
        if (hour < 12) {
            return "morning";
        } else if (hour < 17) {
            return "afternoon";
        } else {
            return "evening";
        }
    }
    
    public String formatConversationalResponse(String baseResponse, String category) {
        StringBuilder formatted = new StringBuilder();
        
        // Add contextual intro if category is provided
        if (category != null && !category.isEmpty()) {
            String contextualIntro = getContextualResponse(category);
            formatted.append(contextualIntro).append(" ");
        }
        
        // Add main response with personality
        String enhancedResponse = addPersonalityToResponse(baseResponse);
        formatted.append(enhancedResponse);
        
        // Add British flair
        return addBritishFlair(formatted.toString());
    }
} 