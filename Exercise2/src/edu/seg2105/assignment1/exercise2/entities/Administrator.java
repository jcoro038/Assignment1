package edu.seg2105.assignment1.exercise2.entities;

import java.util.ArrayList;
import java.util.List;

/**
 * The Administrator class represents an administrative employee with specific tasks.
 * Extends the Employee class.
 * 
 * @autor Hussein Al Osman
 */
public class Administrator extends Employee{

	// List of tasks assigned to the administrator
	List<String> tasks;

	/**
	 * Constructs a new Administrator with the given details.
	 * 
	 * @param firstName the first name of the administrator
	 * @param lastName the last name of the administrator
	 * @param id the ID of the administrator
	 * @param salary the salary of the administrator
	 */
	public Administrator(String firstName, String lastName, String id, double salary) {
		super(firstName, lastName, id, salary);
		tasks = new ArrayList<String>();
	}
	
	/**Adds a task to the list
	 * 
	 * @param task
	 */
	public void addTask(String task) {
		tasks.add(task);
	}
	
	/**
	 * Returns a string representation of the admin's tasks
	 * 
	 * @return the string representation of tasks
	 */
	private String getTasksList() {
		String list = "";
		for (String task : tasks) {
			list += task + "\n";
		}
		return list;
	}
	
	/**
     * Returns a string representation of the administrator's information
     *
     * @return the string info of the admin
     */
    @Override
    public String toString() {
        return "Administrator information:\n"
                + "\tFirst name: " + getFirstName() + "\n"
                + "\tLast name: " + getLastName() + "\n"
                + "\tEmployee ID: " + getId() + "\n"
                + "\tSalary: " + getSalary() + "\n"
                + (tasks.size() > 0 ? "\tList of assigned tasks:" + getTasksList() : "");
                
         
    }
	


}
