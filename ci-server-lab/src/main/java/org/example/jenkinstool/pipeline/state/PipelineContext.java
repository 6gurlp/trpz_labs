package org.example.jenkinstool.pipeline.state;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PipelineContext {

    private final Long id;
    private final String name;
    private PipelineState state;
    private final List<String> history = new ArrayList<>();

    public PipelineContext(Long id, String name) {
        this.id = id;
        this.name = name;
        this.state = new CreatedState();
        history.add(this.state.getName());
    }

    void setState(PipelineState state) {
        this.state = state;
        this.history.add(state.getName());
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCurrentState() {
        return state.getName();
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public void queue() {
        state.queue(this);
    }

    public void start() {
        state.start(this);
    }

    public void succeed() {
        state.succeed(this);
    }

    public void fail() {
        state.fail(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}