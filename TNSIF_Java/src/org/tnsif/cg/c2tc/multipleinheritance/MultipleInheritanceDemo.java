package org.tnsif.cg.c2tc.multipleinheritance;

interface camera{
	void takephoto();
}
interface musicplayer{
	void playmusic();
}

class smartphone implements camera, musicplayer{

	@Override
	public void takephoto() {
		System.out.println("Taking photo with the smartphone camera");
	}
	
	@Override
	public void playmusic() {
		System.out.println("Playing music on the smartphone");
	}	
}

public class MultipleInheritanceDemo {

	public static void main(String[] args) {
		smartphone smart=new smartphone();
		smart.takephoto();
		smart.playmusic();
	}
}
