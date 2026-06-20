package za.ac.tut.spaqueue;
public class SpaQueue
{

	private String[] clientNames;
	private int putCounter;
	private int getCounter;
	
	public SpaQueue(int size)
	{
		clientNames = new String[size];
		putCounter = 0;
		getCounter = 0;
	}
	public void joinQueue(String name) throws QueueFullException
	{
		if(putCounter == clientNames.length)
		{
			throw new QueueFullException(clientNames.length);
		}
		else
		{
			clientNames[putCounter] = name;
			putCounter++;
		}
	}
	public String getNameFromQueue() throws QueueEmptyException
	{
		int inQueue = clientNames.length;
		String name;
		if(getCounter == inQueue)
			throw new QueueEmptyException("The Queue is now empty");
		else
		{
			name = clientNames[getCounter];
			getCounter++;
			putCounter--;
		}
		return name;
	}

}