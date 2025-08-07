package com.spark.jarvis.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.spark.jarvis.R;
import com.spark.jarvis.model.ChatMessage;

import java.util.List;

/**
 * RecyclerView adapter for chat messages in SPARK Jarvis
 */
public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.MessageViewHolder> {
    
    private List<ChatMessage> messages;
    
    public ChatAdapter(List<ChatMessage> messages) {
        this.messages = messages;
    }
    
    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_message, parent, false);
        return new MessageViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        ChatMessage message = messages.get(position);
        holder.bind(message);
    }
    
    @Override
    public int getItemCount() {
        return messages.size();
    }
    
    static class MessageViewHolder extends RecyclerView.ViewHolder {
        
        private CardView userMessageCard;
        private CardView jarvisMessageCard;
        private TextView userMessageText;
        private TextView userMessageTime;
        private TextView jarvisMessageText;
        private TextView jarvisMessageTime;
        
        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            
            userMessageCard = itemView.findViewById(R.id.userMessageCard);
            jarvisMessageCard = itemView.findViewById(R.id.jarvisMessageCard);
            userMessageText = itemView.findViewById(R.id.userMessageText);
            userMessageTime = itemView.findViewById(R.id.userMessageTime);
            jarvisMessageText = itemView.findViewById(R.id.jarvisMessageText);
            jarvisMessageTime = itemView.findViewById(R.id.jarvisMessageTime);
        }
        
        public void bind(ChatMessage message) {
            if (message.getType() == ChatMessage.MessageType.USER) {
                // Show user message
                userMessageCard.setVisibility(View.VISIBLE);
                jarvisMessageCard.setVisibility(View.GONE);
                
                userMessageText.setText(message.getText());
                userMessageTime.setText(message.getTimestamp());
                
            } else {
                // Show JARVIS message
                userMessageCard.setVisibility(View.GONE);
                jarvisMessageCard.setVisibility(View.VISIBLE);
                
                jarvisMessageText.setText(message.getText());
                jarvisMessageTime.setText(message.getTimestamp());
            }
        }
    }
} 