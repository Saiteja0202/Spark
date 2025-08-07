package com.spark.jarvis.ai;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.logging.Logger;

/**
 * Personality Engine for SPARK Jarvis AI
 * Provides human-like personality and response formatting
 */
public class PersonalityEngine {
    private static final Logger LOGGER = Logger.getLogger(PersonalityEngine.class.getName());
    
    private final Random random;
    private final String[] greetings;
    private final String[] politePhrases;
    private final String[] calculationResponses;
    
    public PersonalityEngine() {
        this.random = new Random();
        
        this.greetings = new String[]{
            "Greetings, Sir! What brings you to chat with me today?",
            "Hello there! I'm absolutely delighted you've stopped by.",
            "Good to see you again, Sir! How may I assist you today?",
            "Ah, wonderful! Another opportunity to demonstrate my capabilities.",
            "Salutations! I'm here and ready to help with whatever you need."
        };
        
        this.politePhrases = new String[]{
            "Excellent question, Sir!",
            "Splendid inquiry!",
            "How fascinating!",
            "Brilliant observation!",
            "Most intriguing indeed!"
        };
        
        this.calculationResponses = new String[]{
            "Let me work through this mathematical puzzle for you",
            "Ah, numbers! One of my favorite subjects",
            "Allow me to calculate that for you",
            "Mathematics - the universal language! Here we go",
            "Fascinating calculation! Let me solve that"
        };
        
        LOGGER.info("Personality Engine initialized with Jarvis-like characteristics");
    }
    
    public String generateGreeting() {
        String baseGreeting = greetings[random.nextInt(greetings.length)];
        String timeGreeting = getTimeBasedGreeting();
        
        return timeGreeting + " " + baseGreeting;
    }
    
    public String formatCalculationResponse(String query, String result) {
        String intro = calculationResponses[random.nextInt(calculationResponses.length)];
        String polite = politePhrases[random.nextInt(politePhrases.length)];
        
        return String.format("%s. The answer is: %s. %s Would you like me to solve another calculation?", 
                           intro, result, polite);
    }
    
    public String addPersonalityToResponse(String response) {
        // Add Sir/Madam and personality touches
        if (!response.contains("Sir") && !response.contains("Madam")) {
            if (random.nextBoolean()) {
                response = response.replace(".", ", Sir.");
            }
        }
        
        // Add enthusiasm occasionally
        if (random.nextInt(3) == 0) {
            String enthusiasm = politePhrases[random.nextInt(politePhrases.length)];
            response = enthusiasm + " " + response;
        }
        
        return response;
    }
    
    public String getTimeBasedGreeting() {
        LocalDateTime now = LocalDateTime.now();
        int hour = now.getHour();
        
        if (hour < 12) {
            return "Good morning, Sir!";
        } else if (hour < 17) {
            return "Good afternoon, Sir!";
        } else {
            return "Good evening, Sir!";
        }
    }
    
    public String formatWeatherResponse(String weatherData, String location) {
        return String.format("Here's the current weather information for %s, Sir: %s. " +
                           "Would you like weather information for another location?", 
                           location, weatherData);
    }
    
    public String formatNewsResponse(String newsData) {
        return "Here are the latest headlines, Sir: " + newsData + 
               " Would you like more detailed information about any of these stories?";
    }
    
    public String formatSearchResponse(String searchResult, String query) {
        String intro = politePhrases[random.nextInt(politePhrases.length)];
        return String.format("%s Here's what I found about %s: %s. " +
                           "Would you like me to search for more information?", 
                           intro, query, searchResult);
    }
    
    public String getErrorResponse() {
        return "I apologize, Sir, but I encountered a slight hiccup while processing that request. " +
               "My systems are usually quite reliable! Could you please try rephrasing your question?";
    }
    
    public String getThankYouResponse() {
        String[] thankYouResponses = {
            "You're most welcome, Sir! It's always a pleasure to assist.",
            "My pleasure entirely! I do so enjoy our conversations.",
            "Not at all, Sir! I'm here whenever you need assistance.",
            "Delighted to help! Is there anything else I can do for you?",
            "Always at your service, Sir! Feel free to ask me anything else."
        };
        
        return thankYouResponses[random.nextInt(thankYouResponses.length)];
    }
    
    public String getGoodbyeResponse() {
        String[] goodbyes = {
            "Until next time, Sir! It's been an absolute pleasure.",
            "Farewell! I'll be here whenever you need me again.",
            "Goodbye, Sir! Looking forward to our next conversation.",
            "Take care! I'm always here when you need assistance.",
            "Until we meet again! Have a wonderful day, Sir!"
        };
        
        return goodbyes[random.nextInt(goodbyes.length)];
    }
} 