package Week6;

public class Program_2_SmartPhone implements Program_2_Camera , Program_2_MusicPlayer , Program_2_SmartFeatures{

	@Override
	public void connectToWifi() {
		// TODO Auto-generated method stub
		System.out.println("Connected to WiFi");
	}

	@Override
	public void playMusic() {
		// TODO Auto-generated method stub
		System.out.println("Playing Music....");
	}

	@Override
	public void takePhoto() {
		// TODO Auto-generated method stub
		System.out.println("Photo captured successfully");
	}
	
}
