package br.ufrn.dimap.controllers;

import br.ufrn.dimap.annotations.binding.Body;
import br.ufrn.dimap.annotations.invocation.FireAndForget;
import br.ufrn.dimap.annotations.invocation.PollObject;
import br.ufrn.dimap.annotations.invocation.ResultCallback;
import br.ufrn.dimap.annotations.invocation.SyncWithServer;
import br.ufrn.dimap.annotations.routing.Controller;
import br.ufrn.dimap.annotations.routing.MapGet;

@Controller("invocation")
public class InvocationController {
    @FireAndForget
    @MapGet("/fire-and-forget")
    public void fireAndForget() {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @SyncWithServer
    @MapGet("/sync-with-server")
    public void syncWithServer() {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @PollObject
    @MapGet("/poll-object")
    public Object syncWithServer(@Body Object body) {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return body;
    }

    @ResultCallback
    @MapGet("/result-callback")
    public Object resultCallback(@Body Object body) {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return body;
    }
}
