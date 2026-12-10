package dev.vesper.polyphonic.platform.forge;

//? forge {

/*import dev.vesper.polyphonic.Polyphonic;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(Polyphonic.MOD_ID)
public class ForgeEntrypoint {

	public ForgeEntrypoint() {
		Polyphonic.onInitialize();
	}

	@Mod.EventBusSubscriber(modid = Polyphonic.MOD_ID, value = Dist.CLIENT)
	private static class Client {
		@SubscribeEvent
		public void onClientSetup(final FMLClientSetupEvent event) {
			Polyphonic.onInitializeClient();
		}
	}
}
*///?}
