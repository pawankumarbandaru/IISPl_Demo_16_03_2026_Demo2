package com.iispl.entity;

import java.util.Comparator;
import java.util.Objects;

public class Student implements Comparator<Student>{
	private String sname;
	private int sage;
	
	public Student(String sname, int sage) {
		this.sname = sname;
		this.sage = sage;
	}

	public String getSname() {
		return sname;
	}

	public int getSage() {
		return sage;
	}

	@Override
	public int hashCode() {
		return Objects.hash(sage, sname);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return sage == other.sage && Objects.equals(sname, other.sname);
	}

	@Override
	public int compare(Student o1, Student o2) {
		return 0;
	}
	
}
