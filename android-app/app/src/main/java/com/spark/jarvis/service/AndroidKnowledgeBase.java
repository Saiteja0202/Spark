package com.spark.jarvis.service;

import java.util.*;

/**
 * Android Knowledge Base for SPARK Jarvis
 * Contains comprehensive world knowledge for mobile AI assistant
 */
public class AndroidKnowledgeBase {
    
    private final Map<String, String> worldFacts;
    private final Map<String, String> scienceFacts;
    private final Map<String, String> historyFacts;
    private final Map<String, String> geographyFacts;
    private final Map<String, String> technologyFacts;
    private final Map<String, String> generalKnowledge;
    private final Map<String, String> mathematicsFacts;
    private final Map<String, String> currentEvents;
    
    public AndroidKnowledgeBase() {
        this.worldFacts = new HashMap<>();
        this.scienceFacts = new HashMap<>();
        this.historyFacts = new HashMap<>();
        this.geographyFacts = new HashMap<>();
        this.technologyFacts = new HashMap<>();
        this.generalKnowledge = new HashMap<>();
        this.mathematicsFacts = new HashMap<>();
        this.currentEvents = new HashMap<>();
        
        initializeKnowledgeBase();
    }
    
    private void initializeKnowledgeBase() {
        // World Facts
        worldFacts.put("world population", "The current world population is approximately 8 billion people as of 2024.");
        worldFacts.put("countries count", "There are 195 sovereign countries in the world recognized by the United Nations.");
        worldFacts.put("largest country", "Russia is the largest country by land area, covering over 17.1 million square kilometers.");
        worldFacts.put("smallest country", "Vatican City is the smallest country, with an area of just 0.17 square miles.");
        worldFacts.put("tallest mountain", "Mount Everest is the tallest mountain at 8,848.86 meters (29,031.7 feet) above sea level.");
        worldFacts.put("deepest ocean", "The Mariana Trench in the Pacific Ocean reaches about 11,034 meters deep.");
        worldFacts.put("longest river", "The Nile River is approximately 6,650 kilometers long, making it the longest river.");
        worldFacts.put("largest desert", "Antarctica is technically the largest desert, but the Sahara is the largest hot desert.");
        
        // Science Facts
        scienceFacts.put("speed of light", "Light travels at approximately 299,792,458 meters per second in vacuum.");
        scienceFacts.put("periodic table elements", "The periodic table contains 118 confirmed chemical elements as of 2024.");
        scienceFacts.put("human dna", "Human DNA contains approximately 3 billion base pairs and about 20,000-25,000 genes.");
        scienceFacts.put("gravity earth", "Earth's gravity accelerates objects at approximately 9.8 meters per second squared.");
        scienceFacts.put("photosynthesis", "Plants convert sunlight, CO2, and water into glucose and oxygen through photosynthesis.");
        scienceFacts.put("atom structure", "Atoms consist of protons and neutrons in the nucleus, with electrons orbiting around them.");
        scienceFacts.put("solar system planets", "Our solar system has 8 planets: Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.");
        scienceFacts.put("water formula", "Water's chemical formula is H2O - two hydrogen atoms bonded to one oxygen atom.");
        
        // History Facts
        historyFacts.put("world war 2", "World War II lasted from 1939 to 1945 and was the deadliest conflict in human history.");
        historyFacts.put("india independence", "India gained independence from British colonial rule on August 15, 1947.");
        historyFacts.put("moon landing", "Apollo 11 achieved the first human moon landing on July 20, 1969.");
        historyFacts.put("berlin wall fall", "The Berlin Wall fell on November 9, 1989, leading to German reunification.");
        historyFacts.put("renaissance period", "The Renaissance was a cultural rebirth in Europe from the 14th to 17th centuries.");
        historyFacts.put("industrial revolution", "The Industrial Revolution began in Britain in the late 18th century.");
        historyFacts.put("american independence", "The United States declared independence from Britain on July 4, 1776.");
        
        // Geography Facts
        geographyFacts.put("india capital", "New Delhi is the capital of India.");
        geographyFacts.put("usa capital", "Washington, D.C. is the capital of the United States.");
        geographyFacts.put("france capital", "Paris is the capital of France.");
        geographyFacts.put("japan capital", "Tokyo is the capital of Japan.");
        geographyFacts.put("china capital", "Beijing is the capital of China.");
        geographyFacts.put("russia capital", "Moscow is the capital of Russia.");
        geographyFacts.put("australia capital", "Canberra is the capital of Australia.");
        geographyFacts.put("brazil capital", "Brasília is the capital of Brazil.");
        geographyFacts.put("canada capital", "Ottawa is the capital of Canada.");
        geographyFacts.put("germany capital", "Berlin is the capital of Germany.");
        
        // Indian Geography
        geographyFacts.put("telangana capital", "Hyderabad is the capital of Telangana state.");
        geographyFacts.put("andhra pradesh capital", "Amaravati is the capital of Andhra Pradesh.");
        geographyFacts.put("karnataka capital", "Bengaluru (Bangalore) is the capital of Karnataka.");
        geographyFacts.put("tamil nadu capital", "Chennai is the capital of Tamil Nadu.");
        geographyFacts.put("maharashtra capital", "Mumbai is the capital of Maharashtra.");
        
        // Technology Facts
        technologyFacts.put("internet invention", "The Internet evolved from ARPANET in the 1960s and became public in the 1990s.");
        technologyFacts.put("artificial intelligence", "AI simulates human intelligence in machines to think and learn autonomously.");
        technologyFacts.put("first computer", "ENIAC, completed in 1946, was one of the first electronic general-purpose computers.");
        technologyFacts.put("smartphone history", "The first iPhone was released by Apple in 2007, revolutionizing mobile technology.");
        technologyFacts.put("quantum computing", "Quantum computers use quantum mechanics to process information exponentially faster.");
        technologyFacts.put("blockchain technology", "Blockchain is a distributed ledger technology ensuring secure, transparent transactions.");
        technologyFacts.put("world wide web", "The World Wide Web was invented by Tim Berners-Lee in 1989 at CERN.");
        
        // Mathematics Facts
        mathematicsFacts.put("pi value", "Pi (π) is approximately 3.14159265359 and represents the ratio of circumference to diameter.");
        mathematicsFacts.put("fibonacci sequence", "The Fibonacci sequence starts 0, 1, 1, 2, 3, 5, 8, 13... each number is the sum of the previous two.");
        mathematicsFacts.put("golden ratio", "The golden ratio (φ) is approximately 1.618 and appears frequently in nature and art.");
        mathematicsFacts.put("prime numbers", "Prime numbers are natural numbers greater than 1 divisible only by 1 and themselves.");
        mathematicsFacts.put("euler number", "Euler's number (e) is approximately 2.71828 and is the base of natural logarithms.");
        
        // General Knowledge
        generalKnowledge.put("olympic games", "The Olympic Games occur every four years, alternating between Summer and Winter Olympics.");
        generalKnowledge.put("seven wonders ancient", "Only the Great Pyramid of Giza remains of the original Seven Wonders of the Ancient World.");
        generalKnowledge.put("albert einstein", "Einstein developed relativity theory and won the 1921 Nobel Prize in Physics.");
        generalKnowledge.put("william shakespeare", "Shakespeare wrote 37 plays and 154 sonnets, and is considered the greatest English writer.");
        generalKnowledge.put("human bones", "Adult humans have 206 bones in their body.");
        generalKnowledge.put("world languages", "There are approximately 7,000 languages spoken worldwide.");
        generalKnowledge.put("human heart", "The human heart beats approximately 100,000 times per day.");
        
        // Telugu and Indian Knowledge
        generalKnowledge.put("telugu language", "Telugu is spoken by about 75 million people, primarily in Andhra Pradesh and Telangana.");
        generalKnowledge.put("hyderabad city", "Hyderabad is known as the 'City of Pearls' and 'Cyberabad' for its IT industry.");
        generalKnowledge.put("indian constitution", "The Indian Constitution was adopted on January 26, 1950 (Republic Day).");
        generalKnowledge.put("indian flag", "The Indian tricolor flag has saffron, white, and green stripes with a blue Ashoka Chakra.");
        
        // Current Events (General knowledge that doesn't change frequently)
        currentEvents.put("climate change", "Climate change refers to long-term shifts in global temperatures and weather patterns.");
        currentEvents.put("renewable energy", "Solar, wind, and hydroelectric power are key renewable energy sources.");
        currentEvents.put("space exploration", "Human space exploration includes missions to Mars, the Moon, and the International Space Station.");
        currentEvents.put("artificial intelligence trends", "AI is advancing in areas like machine learning, natural language processing, and robotics.");
    }
    
    public String searchKnowledge(String query) {
        String lowerQuery = query.toLowerCase();
        
        // Search across all knowledge categories
        String result = searchInCategory(lowerQuery, worldFacts, "World Knowledge");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, scienceFacts, "Science");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, historyFacts, "History");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, geographyFacts, "Geography");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, technologyFacts, "Technology");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, mathematicsFacts, "Mathematics");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, generalKnowledge, "General Knowledge");
        if (!result.isEmpty()) return result;
        
        result = searchInCategory(lowerQuery, currentEvents, "Current Information");
        if (!result.isEmpty()) return result;
        
        return "";
    }
    
    private String searchInCategory(String query, Map<String, String> category, String categoryName) {
        // Exact key match first
        for (Map.Entry<String, String> entry : category.entrySet()) {
            if (query.contains(entry.getKey())) {
                return formatKnowledgeResponse(entry.getValue(), categoryName);
            }
        }
        
        // Partial keyword match
        for (Map.Entry<String, String> entry : category.entrySet()) {
            String[] keywords = entry.getKey().split(" ");
            boolean foundMatch = false;
            
            for (String keyword : keywords) {
                if (keyword.length() > 3 && query.contains(keyword)) {
                    foundMatch = true;
                    break;
                }
            }
            
            if (foundMatch) {
                return formatKnowledgeResponse(entry.getValue(), categoryName);
            }
        }
        
        return "";
    }
    
    private String formatKnowledgeResponse(String fact, String category) {
        return String.format("From my %s database: %s\n\nWould you like to know more about this topic, Sir?", 
                            category, fact);
    }
    
    public String getSpecificKnowledge(String topic) {
        String lowerTopic = topic.toLowerCase();
        
        // Handle specific common queries
        if (lowerTopic.contains("capital")) {
            return handleCapitalQuery(lowerTopic);
        } else if (lowerTopic.contains("population")) {
            return handlePopulationQuery(lowerTopic);
        } else if (lowerTopic.contains("time") || lowerTopic.contains("date")) {
            return "I can provide current time and date information. The current time and date depend on your timezone.";
        } else if (lowerTopic.contains("weather")) {
            return "For weather information, I need your location and internet connectivity to provide accurate forecasts.";
        }
        
        return searchKnowledge(topic);
    }
    
    private String handleCapitalQuery(String query) {
        if (query.contains("india")) return "New Delhi is the capital of India.";
        if (query.contains("usa") || query.contains("america")) return "Washington, D.C. is the capital of the United States.";
        if (query.contains("france")) return "Paris is the capital of France.";
        if (query.contains("japan")) return "Tokyo is the capital of Japan.";
        if (query.contains("china")) return "Beijing is the capital of China.";
        if (query.contains("russia")) return "Moscow is the capital of Russia.";
        if (query.contains("telangana")) return "Hyderabad is the capital of Telangana.";
        if (query.contains("andhra pradesh")) return "Amaravati is the capital of Andhra Pradesh.";
        
        return "I can help you find the capital of specific countries or states. Which location are you interested in?";
    }
    
    private String handlePopulationQuery(String query) {
        if (query.contains("world")) return "The world population is approximately 8 billion people as of 2024.";
        if (query.contains("india")) return "India's population is approximately 1.4 billion people, making it the most populous country.";
        if (query.contains("china")) return "China's population is approximately 1.4 billion people.";
        if (query.contains("usa") || query.contains("america")) return "The United States has a population of approximately 335 million people.";
        
        return "I can provide population information for various countries and regions. Which specific location interests you?";
    }
    
    public boolean hasKnowledge(String topic) {
        return !searchKnowledge(topic).isEmpty();
    }
    
    public Set<String> getAllTopics() {
        Set<String> allTopics = new HashSet<>();
        allTopics.addAll(worldFacts.keySet());
        allTopics.addAll(scienceFacts.keySet());
        allTopics.addAll(historyFacts.keySet());
        allTopics.addAll(geographyFacts.keySet());
        allTopics.addAll(technologyFacts.keySet());
        allTopics.addAll(mathematicsFacts.keySet());
        allTopics.addAll(generalKnowledge.keySet());
        allTopics.addAll(currentEvents.keySet());
        return allTopics;
    }
    
    public int getKnowledgeBaseSize() {
        return worldFacts.size() + scienceFacts.size() + historyFacts.size() + 
               geographyFacts.size() + technologyFacts.size() + mathematicsFacts.size() +
               generalKnowledge.size() + currentEvents.size();
    }
} 