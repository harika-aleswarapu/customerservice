package com.demo.customerservice.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
 @Id
 @GeneratedValue(strategy = GenerationType.AUTO)
 private int customerId;
 private String name;
 private String email;
 private long phone;
 private double wallet;
 private LocalDateTime createdAt;
 private LocalDateTime updatedAt;
 public int getCustomerId() {
  return customerId;
 }
 public void setCustomerId(int customerId) {
  this.customerId = customerId;
 }
 public String getName() {
  return name;
 }
 public void setName(String name) {
  this.name = name;
 }
 public String getEmail() {
  return email;
 }
 public void setEmail(String email) {
  this.email = email;
 }
 public double getWallet() {
  return wallet;
 }
 public void setWallet(double wallet) {
  this.wallet = wallet;
 }
 public LocalDateTime getCreatedAt() {
  return createdAt;
 }
 public void setCreatedAt(LocalDateTime createdAt) {
  this.createdAt = createdAt;
 }
 public LocalDateTime getUpdatedAt() {
  return updatedAt;
 }
 public void setUpdatedAt(LocalDateTime updatedAt) {
  this.updatedAt = updatedAt;
 }

 public Customer( String name, String email, long phone, double wallet, LocalDateTime createdAt,
   LocalDateTime updatedAt) {
  super();
 
  this.name = name;
  this.email = email;
  this.phone = phone;
  this.wallet = wallet;
  this.createdAt = createdAt;
  this.updatedAt = updatedAt;
 }
 public Customer() {
  super();
 }
 public long getPhone() {
  return phone;
 }
 public void setPhone(long phone) {
  this.phone = phone;
 } 
}