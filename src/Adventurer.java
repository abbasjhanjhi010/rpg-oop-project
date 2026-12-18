//just a normal dude
//       _
//      /(|
//     (  :
//    __\  \  _____
//  (____)  `|
// (____)|   |
//  (____).__|
//   (___)__.|_____

public class Adventurer extends Player{
	public Adventurer(String name) {
		super(name, 100, 60, 8);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
}
