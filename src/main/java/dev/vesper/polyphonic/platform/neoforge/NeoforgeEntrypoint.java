package dev.vesper.polyphonic.platform.neoforge;

//? neoforge {

/*import dev.vesper.polyphonic.Polyphonic;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(Polyphonic.MOD_ID)
public class NeoforgeEntrypoint {

	public NeoforgeEntrypoint() {
		Polyphonic.onInitialize();
	}

	@EventBusSubscriber(modid = Polyphonic.MOD_ID, value = Dist.CLIENT)
	private static class Client {
		@SubscribeEvent
		public void onClientSetup(final FMLClientSetupEvent event) {
			Polyphonic.onInitializeClient();
		}
	}
}
*///?}
