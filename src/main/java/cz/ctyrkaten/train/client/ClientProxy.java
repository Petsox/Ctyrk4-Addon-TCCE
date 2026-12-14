package cz.ctyrkaten.train.client;

import cz.ctyrkaten.train.client.render.Ctyrk4RenderEnum;
import cz.ctyrkaten.train.common.core.CommonProxy;
import cz.ctyrkaten.train.dev.TuneMessage;
import cz.ctyrkaten.train.dev.client.DevClient;
import train.common.Traincraft;

public class ClientProxy extends CommonProxy {

    @Override
    public void registerRenderers() {
        for (Ctyrk4RenderEnum render : Ctyrk4RenderEnum.values()) {
            Traincraft.instance.traincraftRegistry.registerTrainRenderRecord(render.getSpec());
        }
    }

    @Override
    public void registerDevTools() {
        DevClient.register();
    }

    @Override
    public void enqueueTuning(TuneMessage message) {
        DevClient.enqueue(message);
    }
}
