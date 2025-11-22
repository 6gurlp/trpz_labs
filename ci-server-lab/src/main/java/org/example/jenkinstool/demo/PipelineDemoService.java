package org.example.jenkinstool.demo;

import org.example.jenkinstool.pipeline.state.PipelineContext;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PipelineDemoService {

    private final Map<Long, PipelineContext> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1L);

    public PipelineContext createPipeline(String name) {
        long id = idGenerator.getAndIncrement();
        PipelineContext ctx = new PipelineContext(id, name);
        store.put(id, ctx);
        return ctx;
    }

    public PipelineContext getPipeline(Long id) {
        PipelineContext ctx = store.get(id);
        if (ctx == null) {
            throw new IllegalArgumentException("Pipeline not found: " + id);
        }
        return ctx;
    }

    public PipelineContext queue(Long id) {
        PipelineContext ctx = getPipeline(id);
        ctx.queue();
        return ctx;
    }

    public PipelineContext start(Long id) {
        PipelineContext ctx = getPipeline(id);
        ctx.start();
        return ctx;
    }

    public PipelineContext succeed(Long id) {
        PipelineContext ctx = getPipeline(id);
        ctx.succeed();
        return ctx;
    }

    public PipelineContext fail(Long id) {
        PipelineContext ctx = getPipeline(id);
        ctx.fail();
        return ctx;
    }

    public PipelineContext cancel(Long id) {
        PipelineContext ctx = getPipeline(id);
        ctx.cancel();
        return ctx;
    }
}