package uk.ac.rhul.cs2800.model;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is a module that a student can enroll.
 * 
 * @version 0.1
 * @since 2024-10-29
 */
public class Module {
  private String code; // This module's code
  private String name; // This module's name
  private boolean mnc; // Dunno this yet, but I will try to
  private List<Grade> grades;

  /**
   * Constructor of the simple module class
   * 
   * @param code The module's ID
   * @param name The module's name oh I finally know what mnc is, this means you must pass the
   *        module before you can proceed to the next year of your course
   * @param mnc A mark for if this module is mnc or not
   */
  public Module(String code, String name, boolean mnc) {
    this.code = code;
    this.name = name;
    this.mnc = mnc;
    this.grades = new ArrayList<>(); // init the grade
  }

  // Setter and getters
  /**
   * Module code getter
   * 
   * @return The code of the module.
   */
  public String getCode() {
    return code;
  }

  /**
   * Module code setter
   * 
   * @param code The code to set.
   */
  public void setCode(String code) {
    this.code = code;
  }

  /**
   * Module name getter
   * 
   * @return The name of the module.
   */
  public String getName() {
    return name;
  }

  /**
   * Module name setter
   * 
   * @param name The name to set.
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Module mnc checker.
   * 
   * @return True if the module is mandatory.
   */
  public boolean isMnc() {
    return mnc;
  }

  /**
   * Module mnc setter.
   * 
   * @param mnc True if the module is mandatory.
   */
  public void setMnc(boolean mnc) {
    this.mnc = mnc;
  }

  /**
   * Module grade getter
   * 
   * @return The list of grades.
   */
  public List<Grade> getGrades() {
    return grades;
  }

  /**
   * Module grade setter
   * 
   * @param grades The grades to set.
   */
  public void setGrades(List<Grade> grades) {
    this.grades = grades;
  }
}