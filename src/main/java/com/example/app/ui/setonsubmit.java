package com.example.app.ui;


import com.example.app.model.Message;

import java.util.function.Consumer;

public void setonsubmit(Consumer<Message> onSubmit) {
    this.onSubmit = onSubmit;
}

private Object onSubmit;
