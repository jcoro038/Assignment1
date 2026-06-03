package edu.seg2105.assignment1.exercise2.entities;

/**
 * The Teaching Assistant extends the Instructor class
 * representing an employee that can have a workload
 * of 3 courses at most
 */
public class TeachingAssistant extends Instructor {
	
	private final int max_courses = 3;
	
	/**
     * Constructs a new Teaching Assistant with the specified details.
     *
     * @param firstName the first name of the TA
     * @param lastName the last name of the TA
     * @param id the unique identifier of the TA
     * @param salary the salary of the TA
     */
	public TeachingAssistant(String firstName, String lastName, String id, double salary) {
		super(firstName, lastName, id, salary);
	}
	
	/**
	 * Assigns a course to the TA if they have not yet reached their maximum classes
	 * 
	 * @param course the course to be assigned
	 * @return true if the course was successfully assigned, false otherwise
	 */
	@Override
	public boolean assignCourse(Course course) {
		if (courses.size() < max_courses) {
			courses.add(course);
			return true;
		} else {
			return false;
		}
	}

}
