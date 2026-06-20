package za.ac.tut.spaqueue;

public class QueueFullException extends Exception
{
	private int size;
	
	public QueueFullException(int size)
	{
		this.size = size;
	}
	public String toString()
	{
		return "Queue is FULL...The Maximum size for the day is..." + size;
	}

}