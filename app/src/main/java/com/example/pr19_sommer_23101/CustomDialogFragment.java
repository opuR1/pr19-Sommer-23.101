package com.example.pr19_sommer_23101;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class CustomDialogFragment extends DialogFragment {

    public interface OnMessageSendListener {
        void onMessageSent(String message);
    }

    private OnMessageSendListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (OnMessageSendListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement OnMessageSendListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_custom, null);

        final EditText editTextMessage = view.findViewById(R.id.editTextMessage);

        builder.setView(view)
                .setTitle("Кастомное диалоговое окно")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("Отправить", (dialog, which) -> {
                    String message = editTextMessage.getText().toString();
                    listener.onMessageSent(message);
                })
                .setNegativeButton("Отмена", (dialog, which) -> {
                    dismiss();
                });

        return builder.create();
    }
}