package bcu.sun16.librarysystem.model;

import static org.junit.Assert.*;

import org.junit.Test;


public class BookTest {

	@Test
	public void testPublisherConstructor() {
		
		Book book = new Book(1, "Harry Potter", "J.K. Rowling",
				"1977", "Bloomsbury");
		
		assertEquals("Bloomsbury", book.getPublisher());
	}
	
	
	@Test
	public void testDefaultPublisher() {
		
		Book book = new Book(2, "Matilda", "Roald Dahl", "1988");
		
		assertEquals("Unknown", book.getPublisher());
	}
	
	@Test
	public void testSetPublisher() {
		
		Book book = new Book(3, "The Hunger Games", "Suzanne Collins",
				"2008", "Scholastic");
		
		book.setPublisher("Penguin");
		
		assertEquals("Penguin", book.getPublisher());
				
	}
	
	@Test
	public void testGetDetailslong() {
		
		Book book = new Book(4, "Jane Eyre", "Charlotte Bronte",
				"1847", "Smith, Elder & Co.");
		
		assertTrue(book.getDetailsLong().contains("Jane Eyre"));
	}
	
	@Test
	public void testIsDeleted() {
		Book book = new Book(4, "Jane Eyre", "Charlotte Bronte",
				"1847", "Smith, Elder & Co.");
		
		assertFalse(book.isDeleted());
		
	}

}
