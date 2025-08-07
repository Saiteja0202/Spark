package com.spark.jarvis.ai;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Knowledge Base for SPARK Jarvis AI
 * Contains comprehensive world knowledge and facts
 */
public class KnowledgeBase {
    private static final Logger LOGGER = Logger.getLogger(KnowledgeBase.class.getName());
    
    private final Map<String, String> knowledgeMap;
    
    public KnowledgeBase() {
        this.knowledgeMap = new HashMap<>();
        initializeKnowledge();
        LOGGER.info("Knowledge Base initialized with " + knowledgeMap.size() + " entries");
    }
    
    private void initializeKnowledge() {
        // Science & Technology
        knowledgeMap.put("artificial intelligence", "Artificial Intelligence (AI) is the simulation of human intelligence in machines that are programmed to think and learn like humans.");
        knowledgeMap.put("machine learning", "Machine Learning is a subset of AI that enables computers to learn and make decisions from data without being explicitly programmed.");
        knowledgeMap.put("quantum computing", "Quantum computing uses quantum-mechanical phenomena to perform calculations exponentially faster than classical computers.");
        knowledgeMap.put("blockchain", "Blockchain is a distributed ledger technology that maintains a continuously growing list of records securely linked using cryptography.");
        
        // Geography & Countries
        knowledgeMap.put("india", "India is a South Asian country with a population of over 1.4 billion people. Its capital is New Delhi and largest city is Mumbai.");
        knowledgeMap.put("usa", "The United States of America is a federal republic consisting of 50 states. Its capital is Washington D.C.");
        knowledgeMap.put("mount everest", "Mount Everest is the world's highest mountain peak at 8,848.86 meters (29,031.7 feet) above sea level.");
        knowledgeMap.put("amazon river", "The Amazon River is the longest river in the world, flowing through South America for approximately 6,400 kilometers.");
        
        // History
        knowledgeMap.put("world war 2", "World War II (1939-1945) was the largest and deadliest conflict in human history, involving most of the world's nations.");
        knowledgeMap.put("moon landing", "The first human moon landing occurred on July 20, 1969, when Neil Armstrong and Buzz Aldrin landed on the lunar surface.");
        knowledgeMap.put("internet", "The Internet was developed from ARPANET in the 1960s and became publicly available in the 1990s, revolutionizing global communication.");
        
        // Science Facts
        knowledgeMap.put("solar system", "Our solar system consists of the Sun and eight planets: Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, and Neptune.");
        knowledgeMap.put("dna", "DNA (Deoxyribonucleic Acid) is the hereditary material in humans and almost all other organisms, containing genetic instructions.");
        knowledgeMap.put("speed of light", "The speed of light in vacuum is approximately 299,792,458 meters per second, denoted as 'c' in physics.");
        
        // Animals & Nature
        knowledgeMap.put("blue whale", "The blue whale is the largest animal ever known to have lived on Earth, reaching lengths of up to 30 meters.");
        knowledgeMap.put("photosynthesis", "Photosynthesis is the process by which plants convert sunlight, carbon dioxide, and water into glucose and oxygen.");
        knowledgeMap.put("great barrier reef", "The Great Barrier Reef is the world's largest coral reef system, located off the coast of Queensland, Australia.");
        
        // Technology Companies
        knowledgeMap.put("google", "Google is a multinational technology company specializing in Internet-related services and products, founded in 1998.");
        knowledgeMap.put("microsoft", "Microsoft is an American multinational technology corporation that develops computer software, consumer electronics, and personal computers.");
        knowledgeMap.put("apple", "Apple Inc. is an American multinational technology company that designs and manufactures consumer electronics and software.");
        
        // Space & Astronomy
        knowledgeMap.put("mars", "Mars is the fourth planet from the Sun, known as the 'Red Planet' due to its reddish appearance from iron oxide on its surface.");
        knowledgeMap.put("black hole", "A black hole is a region of spacetime where gravity is so strong that nothing, not even light, can escape from it.");
        knowledgeMap.put("milky way", "The Milky Way is the galaxy that contains our Solar System, with an estimated 100-400 billion stars.");
    }
    
    public String searchKnowledge(String query) {
        String lowerQuery = query.toLowerCase();
        
        // Direct match
        for (Map.Entry<String, String> entry : knowledgeMap.entrySet()) {
            if (lowerQuery.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        // Partial matches
        for (Map.Entry<String, String> entry : knowledgeMap.entrySet()) {
            String[] queryWords = lowerQuery.split("\\s+");
            String[] keyWords = entry.getKey().split("\\s+");
            
            for (String queryWord : queryWords) {
                for (String keyWord : keyWords) {
                    if (queryWord.equals(keyWord) && queryWord.length() > 3) {
                        return entry.getValue();
                    }
                }
            }
        }
        
        return "";
    }
    
    public String getKnowledgeResponse(String query) {
        String knowledge = searchKnowledge(query);
        if (!knowledge.isEmpty()) {
            return knowledge + "\n\nWould you like to know more about this topic, Sir?";
        } else {
            return "I'd be happy to help you learn about that topic, Sir! While I don't have specific information " +
                   "about that in my current knowledge base, I can assist with science, technology, geography, " +
                   "history, and many other subjects. Please feel free to ask another question!";
        }
    }
    
    public String getBasicKnowledge(String topic) {
        String knowledge = searchKnowledge(topic);
        if (!knowledge.isEmpty()) {
            return "Here's what I know about " + topic + ": " + knowledge;
        } else {
            return "I don't have specific information about " + topic + " in my knowledge base currently, " +
                   "but I'm always learning! Please ask me about science, technology, geography, or history.";
        }
    }
} 