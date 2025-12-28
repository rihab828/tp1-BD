/*
 * Copyright (C) 2016 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.example.wordlistsql;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/**
 * Implements a simple Adapter for a RecyclerView. Demonstrates how to add a click handler for each
 * item in the ViewHolder.
 */
public class WordListAdapter extends RecyclerView.Adapter<WordListAdapter.WordViewHolder> {

    public WordListAdapter(MainActivity context, LayoutInflater mInflater) {
        this.mInflater = mInflater;
    }

    /** Custom view holder with a text view and two buttons. */
    static class WordViewHolder extends RecyclerView.ViewHolder {
        public final TextView wordItemView;
        Button delete_button;
        Button edit_button;

        public WordViewHolder(View itemView) {
            super(itemView);
            wordItemView = (TextView) itemView.findViewById(R.id.word);
            delete_button = (Button) itemView.findViewById(R.id.delete_button);
            edit_button = (Button) itemView.findViewById(R.id.edit_button);
        }
    }

    private static final String TAG = WordListAdapter.class.getSimpleName();
    WordListOpenHelper mDB;

    public static final String EXTRA_ID = "ID";
    public static final String EXTRA_WORD = "WORD";

    private final LayoutInflater mInflater;
    Context mContext;

    public WordListAdapter(Context context, WordListOpenHelper db) {
        mInflater = LayoutInflater.from(context);
        mContext = context;
        mDB = db;
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = mInflater.inflate(R.layout.wordlist_item, parent, false);
        return new WordViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(WordViewHolder holder, int position) {
        WordItem current = mDB.query(position);
        holder.wordItemView.setText(current.getWord());
        // Conserver une référence au détenteur de la vue pour l'écouteur de clic
        final WordViewHolder h = holder ; // doit être final pour être utilisé dans le rappel

// Attacher un écouteur de clic au bouton SUPPRIMER.
        holder.delete_button.setOnClickListener(
                new MyButtonOnClickListener(current.getId(), null) {

                    @Override
                    public void onClick(View v ) {
                        int deleted = mDB.delete(id);
                        if (deleted >= 0)
                            notifyItemRemoved(h.getBindingAdapterPosition());
                    }
                });


    }

    @Override

    public int getItemCount() {
        return (int) mDB.count();

        // Placeholder so we can see some mock data.

    }


}
