package sqa.lab.service;

import java.util.List;

/*
 * Lab 9.1
 * นางสาวนิภาดา ญายะนันท์ รหัสนักศึกษา 663380507-9 Section 1
 */

public class MovieServiceStub implements MovieService {
	@Override
	public List<String> getMovies(String location, String date) {
		return List.of(
				"The Odyssey - VIP cinema",
				"Spider-Man: Brand New Day - VIP cinema",
				"The End of Oak Street - VIP cinema",
				"Niu Lai - Normal cinema"
				);
	}

}
