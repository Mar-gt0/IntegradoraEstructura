package com.example.biblioteca.service;

import org.springframework.stereotype.Service;

import com.example.biblioteca.dataEstructures.ArrayStack;
import com.example.biblioteca.models.HistoryActions;

@Service
public class HistoryService {
      private ArrayStack<HistoryActions> stack = new ArrayStack<>(100);

        public void push(HistoryActions action) { stack.push(action); }

        public HistoryActions pop() { return stack.pop(); }

        public boolean isEmpty() { return stack.isEmpty(); }

}
