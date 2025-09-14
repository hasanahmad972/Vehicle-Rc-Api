package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Vehicle {
 @Id
 @Column
 int userId;
 @Column
 int id;
 @Column
 String title;
 @Column
 String body;
 public int getUserId() {
	return userId;
 }
 public void setUserId(int userId) {
	this.userId = userId;
 }
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public String getTitle() {
	return title;
 }
 public void setTitle(String title) {
	this.title = title;
 }
 public String getBody() {
	return body;
 }
 public void setBody(String body) {
	this.body = body;
 }
}
