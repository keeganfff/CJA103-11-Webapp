package com.event.model;

import java.util.*;
import java.sql.*;

public class EventJDBCDAO implements EventDAO_interface {

	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/momento?serverTimezone=Asia/Taipei";
	String userid = "root";
	String passwd = "rexkeegan0988";  // 請改成你的密碼

	private static final String INSERT_STMT = 
		"INSERT INTO EVENT (ORGANIZER_ID,TYPE_ID,EMP_ID,STATUS,REVIEW_STATUS,TITLE,CONTENT,PLACE,STARTED_AT,ENDED_AT,EVENT_AT,PUBLISHED_AT) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	private static final String GET_ALL_STMT = 
		"SELECT * FROM EVENT order by EVENT_ID";
	private static final String GET_ONE_STMT = 
		"SELECT * FROM EVENT where EVENT_ID = ?";
	private static final String DELETE = 
		"DELETE FROM EVENT where EVENT_ID = ?";
	private static final String UPDATE = 
		"UPDATE EVENT set ORGANIZER_ID=?, TYPE_ID=?, EMP_ID=?, STATUS=?, REVIEW_STATUS=?, TITLE=?, CONTENT=?, PLACE=?, STARTED_AT=?, ENDED_AT=?, EVENT_AT=?, PUBLISHED_AT=? where EVENT_ID = ?";

	@Override
	public void insert(EventVO eventVO) {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(INSERT_STMT);

			pstmt.setInt(1, eventVO.getOrganizerId());
			pstmt.setInt(2, eventVO.getTypeId());
			pstmt.setObject(3, eventVO.getEmpId());
			pstmt.setObject(4, eventVO.getStatus());
			pstmt.setObject(5, eventVO.getReviewStatus());
			pstmt.setString(6, eventVO.getTitle());
			pstmt.setString(7, eventVO.getContent());
			pstmt.setString(8, eventVO.getPlace());
			pstmt.setTimestamp(9, eventVO.getStartedAt());
			pstmt.setTimestamp(10, eventVO.getEndedAt());
			pstmt.setTimestamp(11, eventVO.getEventAt());
			pstmt.setTimestamp(12, eventVO.getPublishedAt());

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	@Override
	public void update(EventVO eventVO) {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(UPDATE);

			pstmt.setInt(1, eventVO.getOrganizerId());
			pstmt.setInt(2, eventVO.getTypeId());
			pstmt.setObject(3, eventVO.getEmpId());
			pstmt.setObject(4, eventVO.getStatus());
			pstmt.setObject(5, eventVO.getReviewStatus());
			pstmt.setString(6, eventVO.getTitle());
			pstmt.setString(7, eventVO.getContent());
			pstmt.setString(8, eventVO.getPlace());
			pstmt.setTimestamp(9, eventVO.getStartedAt());
			pstmt.setTimestamp(10, eventVO.getEndedAt());
			pstmt.setTimestamp(11, eventVO.getEventAt());
			pstmt.setTimestamp(12, eventVO.getPublishedAt());
			pstmt.setInt(13, eventVO.getEventId());

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	@Override
	public void delete(Integer eventId) {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(DELETE);

			pstmt.setInt(1, eventId);

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	@Override
	public EventVO findByPrimaryKey(Integer eventId) {
		EventVO eventVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ONE_STMT);

			pstmt.setInt(1, eventId);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				eventVO = new EventVO();
				eventVO.setEventId(rs.getInt("EVENT_ID"));
				eventVO.setOrganizerId(rs.getInt("ORGANIZER_ID"));
				eventVO.setTypeId(rs.getInt("TYPE_ID"));
				eventVO.setEmpId(rs.getInt("EMP_ID"));
				eventVO.setStatus(rs.getInt("STATUS"));
				eventVO.setReviewStatus(rs.getInt("REVIEW_STATUS"));
				eventVO.setTitle(rs.getString("TITLE"));
				eventVO.setContent(rs.getString("CONTENT"));
				eventVO.setPlace(rs.getString("PLACE"));
				eventVO.setStartedAt(rs.getTimestamp("STARTED_AT"));
				eventVO.setEndedAt(rs.getTimestamp("ENDED_AT"));
				eventVO.setEventAt(rs.getTimestamp("EVENT_AT"));
				eventVO.setPublishedAt(rs.getTimestamp("PUBLISHED_AT"));
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
		return eventVO;
	}

	@Override
	public List<EventVO> getAll() {
		List<EventVO> list = new ArrayList<EventVO>();
		EventVO eventVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ALL_STMT);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				eventVO = new EventVO();
				eventVO.setEventId(rs.getInt("EVENT_ID"));
				eventVO.setOrganizerId(rs.getInt("ORGANIZER_ID"));
				eventVO.setTypeId(rs.getInt("TYPE_ID"));
				eventVO.setEmpId(rs.getInt("EMP_ID"));
				eventVO.setStatus(rs.getInt("STATUS"));
				eventVO.setReviewStatus(rs.getInt("REVIEW_STATUS"));
				eventVO.setTitle(rs.getString("TITLE"));
				eventVO.setContent(rs.getString("CONTENT"));
				eventVO.setPlace(rs.getString("PLACE"));
				eventVO.setStartedAt(rs.getTimestamp("STARTED_AT"));
				eventVO.setEndedAt(rs.getTimestamp("ENDED_AT"));
				eventVO.setEventAt(rs.getTimestamp("EVENT_AT"));
				eventVO.setPublishedAt(rs.getTimestamp("PUBLISHED_AT"));
				list.add(eventVO);
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
		return list;
	}
}
