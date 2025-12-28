package com.event.model;

import java.sql.Timestamp;

public class EventVO implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	private Integer eventId;
	private Integer organizerId;
	private Integer typeId;
	private Integer empId;
	private Integer status;
	private Integer reviewStatus;
	private String title;
	private String content;
	private String place;
	private Timestamp startedAt;
	private Timestamp endedAt;
	private Timestamp eventAt;
	private Timestamp publishedAt;

	public Integer getEventId() {
		return eventId;
	}
	public void setEventId(Integer eventId) {
		this.eventId = eventId;
	}
	public Integer getOrganizerId() {
		return organizerId;
	}
	public void setOrganizerId(Integer organizerId) {
		this.organizerId = organizerId;
	}
	public Integer getTypeId() {
		return typeId;
	}
	public void setTypeId(Integer typeId) {
		this.typeId = typeId;
	}
	public Integer getEmpId() {
		return empId;
	}
	public void setEmpId(Integer empId) {
		this.empId = empId;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public Integer getReviewStatus() {
		return reviewStatus;
	}
	public void setReviewStatus(Integer reviewStatus) {
		this.reviewStatus = reviewStatus;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getPlace() {
		return place;
	}
	public void setPlace(String place) {
		this.place = place;
	}
	public Timestamp getStartedAt() {
		return startedAt;
	}
	public void setStartedAt(Timestamp startedAt) {
		this.startedAt = startedAt;
	}
	public Timestamp getEndedAt() {
		return endedAt;
	}
	public void setEndedAt(Timestamp endedAt) {
		this.endedAt = endedAt;
	}
	public Timestamp getEventAt() {
		return eventAt;
	}
	public void setEventAt(Timestamp eventAt) {
		this.eventAt = eventAt;
	}
	public Timestamp getPublishedAt() {
		return publishedAt;
	}
	public void setPublishedAt(Timestamp publishedAt) {
		this.publishedAt = publishedAt;
	}
}
