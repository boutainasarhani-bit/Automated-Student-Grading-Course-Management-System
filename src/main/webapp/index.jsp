<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Student Grade Management System - Track academic progress, manage grades, and enhance educational outcomes">
    <title>Student Grade System | Academic Portal 2025</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Roboto:wght@300;400;500&display=swap" rel="stylesheet">
    <style type="text/css">
        :root {
            --primary: #009688;
            --primary-light: #4db6ac;
            --primary-dark: #00695c;
            --secondary: #263238;
            --accent: #ff6b35;
            --success: #4caf50;
            --warning: #ff9800;
            --text-primary: #263238;
            --text-secondary: #546e7a;
            --text-light: #ffffff;
            --bg-white: #ffffff;
            --bg-light: #f8f9fa;
            --bg-dark: #1a237e;
            --border-light: #e0e0e0;
            --shadow-sm: 0 2px 8px rgba(0, 150, 136, 0.08);
            --shadow-md: 0 4px 12px rgba(0, 150, 136, 0.12);
            --shadow-lg: 0 8px 24px rgba(0, 150, 136, 0.15);
            --border-radius-sm: 6px;
            --border-radius-md: 10px;
            --border-radius-lg: 16px;
            --border-radius-xl: 24px;
            --spacing-xs: 4px;
            --spacing-sm: 12px;
            --spacing-md: 20px;
            --spacing-lg: 32px;
            --spacing-xl: 48px;
            --transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Roboto', sans-serif;
            background: linear-gradient(135deg, #f8f9fa 0%, #e8f5e9 100%);
            color: var(--text-primary);
            line-height: 1.6;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            overflow-x: hidden;
        }

        h1, h2, h3, h4 {
            font-family: 'Poppins', sans-serif;
            font-weight: 600;
            line-height: 1.2;
        }

        .loading-overlay {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(135deg, var(--primary) 0%, var(--primary-dark) 100%);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            z-index: 99999;
            opacity: 1;
            visibility: visible;
            transition: opacity 0.5s ease-out, visibility 0.5s ease-out;
        }

        .loading-overlay.hidden {
            opacity: 0;
            visibility: hidden;
            pointer-events: none;
        }

        .loading-spinner {
            width: 70px;
            height: 70px;
            border: 5px solid rgba(255, 255, 255, 0.3);
            border-top: 5px solid var(--text-light);
            border-radius: 50%;
            animation: spin 1s ease-in-out infinite;
            margin-bottom: var(--spacing-md);
        }

        .loading-text {
            color: var(--text-light);
            font-size: 1.2rem;
            font-weight: 500;
            letter-spacing: 1px;
        }

        @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }

        .site-header {
            background: var(--bg-white);
            padding: var(--spacing-md) var(--spacing-lg);
            position: sticky;
            top: 0;
            z-index: 1000;
            box-shadow: var(--shadow-sm);
            backdrop-filter: blur(10px);
            background: rgba(255, 255, 255, 0.95);
        }

        .header-container {
            max-width: 1400px;
            margin: 0 auto;
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: var(--spacing-md);
        }

        .logo {
            display: flex;
            align-items: center;
            gap: var(--spacing-sm);
            text-decoration: none;
            color: var(--primary);
            transition: var(--transition);
        }

        .logo:hover {
            transform: translateY(-2px);
        }

        .logo-icon {
            font-size: 2.2rem;
            color: var(--primary);
            background: linear-gradient(135deg, var(--primary-light), var(--primary));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }

        .logo-text {
            font-size: 1.8rem;
            font-weight: 700;
            background: linear-gradient(135deg, var(--primary), var(--primary-dark));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }

        .header-actions {
            display: flex;
            gap: var(--spacing-sm);
            align-items: center;
        }

        .current-time {
            background: var(--primary-light);
            color: var(--text-light);
            padding: var(--spacing-xs) var(--spacing-sm);
            border-radius: var(--border-radius-sm);
            font-size: 0.9rem;
            font-weight: 500;
        }

        .hero-section {
            background: linear-gradient(135deg, 
                rgba(0, 150, 136, 0.95) 0%, 
                rgba(0, 105, 92, 0.95) 100%),
                url('https://images.unsplash.com/photo-1523050854058-8df90110c9f1?ixlib=rb-4.0.3&auto=format&fit=crop&w=1600&q=80');
            background-size: cover;
            background-position: center;
            background-attachment: fixed;
            color: var(--text-light);
            padding: var(--spacing-xl) var(--spacing-lg);
            position: relative;
            overflow: hidden;
        }

        .hero-section::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: radial-gradient(circle at 30% 50%, rgba(77, 182, 172, 0.3), transparent 50%);
        }

        .hero-container {
            max-width: 1200px;
            margin: 0 auto;
            position: relative;
            z-index: 1;
            text-align: center;
        }

        .hero-title {
            font-size: 3.5rem;
            margin-bottom: var(--spacing-md);
            animation: fadeInUp 0.8s ease-out;
            text-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
        }

        .hero-subtitle {
            font-size: 1.3rem;
            margin-bottom: var(--spacing-xl);
            opacity: 0.95;
            max-width: 800px;
            margin-left: auto;
            margin-right: auto;
            animation: fadeInUp 1s ease-out 0.2s both;
        }

        @keyframes fadeInUp {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .auth-buttons {
            display: flex;
            gap: var(--spacing-md);
            justify-content: center;
            flex-wrap: wrap;
            animation: fadeInUp 1s ease-out 0.4s both;
        }

        .btn {
            padding: var(--spacing-md) var(--spacing-xl);
            border-radius: var(--border-radius-lg);
            font-size: 1.1rem;
            font-weight: 600;
            text-decoration: none;
            transition: var(--transition);
            border: none;
            cursor: pointer;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: var(--spacing-sm);
            min-width: 220px;
            position: relative;
            overflow: hidden;
        }

        .btn::before {
            content: '';
            position: absolute;
            top: 50%;
            left: 50%;
            width: 0;
            height: 0;
            border-radius: 50%;
            background: rgba(255, 255, 255, 0.2);
            transform: translate(-50%, -50%);
            transition: width 0.6s, height 0.6s;
        }

        .btn:hover::before {
            width: 300px;
            height: 300px;
        }

        .btn-login {
            background: var(--bg-white);
            color: var(--primary);
            border: 2px solid var(--bg-white);
            box-shadow: var(--shadow-md);
        }

        .btn-login:hover {
            transform: translateY(-3px);
            box-shadow: var(--shadow-lg);
            background: transparent;
            color: var(--text-light);
        }

        .btn-register {
            background: linear-gradient(135deg, var(--accent), #ff8c42);
            color: var(--text-light);
            border: 2px solid transparent;
            box-shadow: var(--shadow-md);
        }

        .btn-register:hover {
            transform: translateY(-3px);
            box-shadow: var(--shadow-lg);
            background: linear-gradient(135deg, #ff8c42, var(--accent));
        }

        .features-section {
            padding: var(--spacing-xl) var(--spacing-lg);
            background: var(--bg-white);
        }

        .section-container {
            max-width: 1400px;
            margin: 0 auto;
        }

        .section-title {
            text-align: center;
            font-size: 2.5rem;
            color: var(--primary-dark);
            margin-bottom: var(--spacing-xl);
            position: relative;
        }

        .section-title::after {
            content: '';
            display: block;
            width: 100px;
            height: 4px;
            background: linear-gradient(90deg, var(--primary), var(--accent));
            margin: var(--spacing-sm) auto 0;
            border-radius: 2px;
        }

        .features-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: var(--spacing-lg);
            margin-top: var(--spacing-lg);
        }

        .feature-card {
            background: var(--bg-white);
            border-radius: var(--border-radius-lg);
            padding: var(--spacing-lg);
            box-shadow: var(--shadow-sm);
            transition: var(--transition);
            border-top: 4px solid transparent;
            position: relative;
            overflow: hidden;
        }

        .feature-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            height: 4px;
            background: linear-gradient(90deg, var(--primary), var(--primary-light));
            transform: translateX(-100%);
            transition: transform 0.6s ease;
        }

        .feature-card:hover {
            transform: translateY(-8px);
            box-shadow: var(--shadow-lg);
        }

        .feature-card:hover::before {
            transform: translateX(0);
        }

        .feature-icon {
            font-size: 2.8rem;
            background: linear-gradient(135deg, var(--primary), var(--primary-light));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            margin-bottom: var(--spacing-md);
            transition: var(--transition);
        }

        .feature-card:hover .feature-icon {
            transform: scale(1.1) rotate(5deg);
        }

        .feature-title {
            font-size: 1.4rem;
            color: var(--primary-dark);
            margin-bottom: var(--spacing-sm);
        }

        .feature-desc {
            color: var(--text-secondary);
            line-height: 1.7;
        }

        .stats-section {
            background: linear-gradient(135deg, var(--primary-dark), var(--primary));
            color: var(--text-light);
            padding: var(--spacing-xl) var(--spacing-lg);
            position: relative;
            overflow: hidden;
        }

        .stats-section::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100" preserveAspectRatio="none"><path fill="%23ffffff" opacity="0.05" d="M0,0 L100,0 L100,100 Z"/></svg>');
            background-size: cover;
        }

        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: var(--spacing-lg);
            max-width: 1400px;
            margin: 0 auto;
            position: relative;
            z-index: 1;
        }

        .stat-item {
            padding: var(--spacing-lg);
            text-align: center;
            background: rgba(255, 255, 255, 0.1);
            border-radius: var(--border-radius-lg);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.2);
            transition: var(--transition);
        }

        .stat-item:hover {
            transform: translateY(-5px);
            background: rgba(255, 255, 255, 0.15);
            border-color: rgba(255, 255, 255, 0.3);
        }

        .stat-number {
            font-size: 3.5rem;
            font-weight: 700;
            margin-bottom: var(--spacing-xs);
            background: linear-gradient(135deg, #ffffff, #e0f7fa);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }

        .stat-label {
            font-size: 1.1rem;
            opacity: 0.9;
            font-weight: 500;
        }

        .activities-section {
            padding: var(--spacing-xl) var(--spacing-lg);
            background: var(--bg-light);
        }

        .activities-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: var(--spacing-lg);
            margin-top: var(--spacing-lg);
        }

        .activity-card {
            background: var(--bg-white);
            border-radius: var(--border-radius-lg);
            overflow: hidden;
            box-shadow: var(--shadow-sm);
            transition: var(--transition);
            position: relative;
        }

        .activity-card:hover {
            transform: translateY(-5px);
            box-shadow: var(--shadow-lg);
        }

        .activity-img {
            width: 100%;
            height: 200px;
            object-fit: cover;
            transition: var(--transition);
        }

        .activity-card:hover .activity-img {
            transform: scale(1.05);
        }

        .activity-badge {
            position: absolute;
            top: var(--spacing-md);
            right: var(--spacing-md);
            background: var(--accent);
            color: var(--text-light);
            padding: var(--spacing-xs) var(--spacing-sm);
            border-radius: var(--border-radius-sm);
            font-size: 0.8rem;
            font-weight: 600;
        }

        .activity-content {
            padding: var(--spacing-lg);
        }

        .activity-title {
            font-size: 1.3rem;
            color: var(--primary-dark);
            margin-bottom: var(--spacing-sm);
        }

        .activity-date {
            color: var(--primary);
            font-size: 0.95rem;
            display: flex;
            align-items: center;
            gap: var(--spacing-xs);
            font-weight: 500;
        }

        .site-footer {
            background: linear-gradient(135deg, var(--secondary), #1a1a2e);
            color: var(--text-light);
            padding: var(--spacing-xl) var(--spacing-lg);
            margin-top: auto;
        }

        .footer-container {
            max-width: 1400px;
            margin: 0 auto;
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: var(--spacing-xl);
        }

        .footer-column {
            padding: var(--spacing-md);
        }

        .footer-title {
            font-size: 1.3rem;
            margin-bottom: var(--spacing-lg);
            color: var(--text-light);
            position: relative;
            padding-bottom: var(--spacing-sm);
        }

        .footer-title::after {
            content: '';
            position: absolute;
            bottom: 0;
            left: 0;
            width: 50px;
            height: 3px;
            background: var(--primary);
            border-radius: 2px;
        }

        .footer-about {
            line-height: 1.7;
            opacity: 0.9;
            margin-top: var(--spacing-md);
        }

        .footer-links {
            list-style: none;
        }

        .footer-links li {
            margin-bottom: var(--spacing-sm);
            transition: var(--transition);
        }

        .footer-links li:hover {
            transform: translateX(5px);
        }

        .footer-links a, .footer-links li {
            color: var(--text-light);
            text-decoration: none;
            opacity: 0.9;
            transition: var(--transition);
            display: flex;
            align-items: center;
            gap: var(--spacing-sm);
        }

        .footer-links a:hover, .footer-links li:hover {
            opacity: 1;
            color: var(--primary-light);
        }

        .footer-bottom {
            text-align: center;
            padding-top: var(--spacing-xl);
            margin-top: var(--spacing-xl);
            border-top: 1px solid rgba(255, 255, 255, 0.1);
            opacity: 0.8;
            font-size: 0.95rem;
            max-width: 1400px;
            margin: 0 auto;
        }

        .back-to-top {
            position: fixed;
            bottom: var(--spacing-lg);
            right: var(--spacing-lg);
            background: var(--primary);
            color: var(--text-light);
            width: 50px;
            height: 50px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            text-decoration: none;
            box-shadow: var(--shadow-md);
            opacity: 0;
            visibility: hidden;
            transition: var(--transition);
            z-index: 100;
        }

        .back-to-top.visible {
            opacity: 1;
            visibility: visible;
        }

        .back-to-top:hover {
            background: var(--primary-dark);
            transform: translateY(-3px);
            box-shadow: var(--shadow-lg);
        }

        @media (max-width: 1024px) {
            .hero-title {
                font-size: 2.8rem;
            }
            
            .section-title {
                font-size: 2.2rem;
            }
        }

        @media (max-width: 768px) {
            .header-container {
                flex-direction: column;
                text-align: center;
                gap: var(--spacing-sm);
            }
            
            .hero-title {
                font-size: 2.3rem;
            }
            
            .hero-subtitle {
                font-size: 1.1rem;
            }
            
            .auth-buttons {
                flex-direction: column;
                align-items: center;
            }
            
            .btn {
                width: 100%;
                max-width: 320px;
            }
            
            .section-title {
                font-size: 2rem;
            }
            
            .features-grid {
                grid-template-columns: 1fr;
            }
            
            .stats-grid {
                grid-template-columns: repeat(2, 1fr);
            }
        }

        @media (max-width: 480px) {
            .hero-title {
                font-size: 2rem;
            }
            
            .stats-grid {
                grid-template-columns: 1fr;
            }
            
            .activities-grid {
                grid-template-columns: 1fr;
            }
            
            .footer-container {
                grid-template-columns: 1fr;
            }
        }

        .notification {
            position: fixed;
            bottom: var(--spacing-lg);
            left: 50%;
            transform: translateX(-50%) translateY(100px);
            background: var(--success);
            color: var(--text-light);
            padding: var(--spacing-md) var(--spacing-lg);
            border-radius: var(--border-radius-md);
            box-shadow: var(--shadow-lg);
            z-index: 1000;
            transition: transform 0.4s cubic-bezier(0.68, -0.55, 0.265, 1.55);
            display: flex;
            align-items: center;
            gap: var(--spacing-sm);
            max-width: 400px;
            text-align: center;
        }

        .notification.show {
            transform: translateX(-50%) translateY(0);
        }
    </style>
</head>
<body>
    <div class="loading-overlay" id="loadingOverlay">
        <div class="loading-spinner"></div>
        <div class="loading-text">Loading Academic Portal...</div>
    </div>

    <header class="site-header">
        <div class="header-container">
            <a href="index.jsp" class="logo">
                <i class="fas fa-graduation-cap logo-icon"></i>
                <span class="logo-text">Student Grade System</span>
            </a>
            <div class="header-actions">
                <div class="current-time" id="currentTime">
                    <i class="fas fa-clock"></i>
                    <span id="timeDisplay"></span>
                </div>
            </div>
        </div>
    </header>

    <section class="hero-section">
        <div class="hero-container">
            <h1 class="hero-title">Elevate Academic Excellence</h1>
            <p class="hero-subtitle">A comprehensive platform for managing grades, tracking progress, and fostering student success. Experience seamless integration between educators and learners.</p>
            <div class="auth-buttons">
                <a href="login" class="btn btn-login">
                    <i class="fas fa-sign-in-alt"></i> Access Portal
                </a>
                <a href="Register" class="btn btn-register">
                    <i class="fas fa-user-plus"></i> Join Now
                </a>
            </div>
        </div>
    </section>

    <section class="features-section">
        <div class="section-container">
            <h2 class="section-title">Advanced Academic Features</h2>
            <div class="features-grid">
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-chart-line"></i>
                    </div>
                    <h3 class="feature-title">Intelligent Grade Analytics</h3>
                    <p class="feature-desc">AI-powered insights with predictive analytics for academic performance and personalized learning paths.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-tasks"></i>
                    </div>
                    <h3 class="feature-title">Smart Assignment Hub</h3>
                    <p class="feature-desc">Automated submission tracking with plagiarism detection and real-time feedback system.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-calendar-alt"></i>
                    </div>
                    <h3 class="feature-title">Dynamic Course Management</h3>
                    <p class="feature-desc">Interactive course dashboards with integrated calendars, resources, and collaborative tools.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-calculator"></i>
                    </div>
                    <h3 class="feature-title">Advanced GPA Insights</h3>
                    <p class="feature-desc">Real-time GPA projection with semester forecasting and comparative analysis tools.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-download"></i>
                    </div>
                    <h3 class="feature-title">Comprehensive Reports</h3>
                    <p class="feature-desc">Customizable report generation with visual analytics and multi-format export capabilities.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-shield-check"></i>
                    </div>
                    <h3 class="feature-title">Enterprise Security</h3>
                    <p class="feature-desc">Military-grade encryption with biometric authentication and audit trail for all academic activities.</p>
                </div>
            </div>
        </div>
    </section>

    <section class="stats-section">
        <div class="section-container">
            <h2 class="section-title" style="color: var(--text-light);">Academic Excellence Dashboard</h2>
            <div class="stats-grid">
                <div class="stat-item">
                    <div class="stat-number" data-count="1500">0</div>
                    <div class="stat-label">Active Students</div>
                </div>
                <div class="stat-item">
                    <div class="stat-number" data-count="85">0</div>
                    <div class="stat-label">Academic Courses</div>
                </div>
                <div class="stat-item">
                    <div class="stat-number" data-count="99.7">0</div>
                    <div class="stat-label">Uptime %</div>
                </div>
                <div class="stat-item">
                    <div class="stat-number" data-count="98">0</div>
                    <div class="stat-label">Satisfaction Rate</div>
                </div>
            </div>
        </div>
    </section>

    <section class="activities-section">
        <div class="section-container">
            <h2 class="section-title">Upcoming Academic Events</h2>
            <div class="activities-grid">
                <div class="activity-card">
                    <div class="activity-badge">Important</div>
                    <img src="https://images.unsplash.com/photo-1516321497487-e288fb19713f?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" alt="Midterm Exams" class="activity-img">
                    <div class="activity-content">
                        <h3 class="activity-title">Midterm Examination Period</h3>
                        <p class="activity-date"><i class="fas fa-calendar-day"></i> October 25-30, 2025</p>
                    </div>
                </div>
                <div class="activity-card">
                    <div class="activity-badge">New</div>
                    <img src="https://images.unsplash.com/photo-1503676260728-1c00da094a0b?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" alt="Research Symposium" class="activity-img">
                    <div class="activity-content">
                        <h3 class="activity-title">Annual Research Symposium</h3>
                        <p class="activity-date"><i class="fas fa-calendar-day"></i> November 10-12, 2025</p>
                    </div>
                </div>
                <div class="activity-card">
                    <div class="activity-badge">Critical</div>
                    <img src="https://images.unsplash.com/photo-1606761568499-6d2451b23c66?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" alt="Final Exams" class="activity-img">
                    <div class="activity-content">
                        <h3 class="activity-title">Final Examination Schedule</h3>
                        <p class="activity-date"><i class="fas fa-calendar-day"></i> December 1-15, 2025</p>
                    </div>
                </div>
                <div class="activity-card">
                    <div class="activity-badge">Result</div>
                    <img src="https://images.unsplash.com/photo-1544717305-2782549b5136?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" alt="Grade Release" class="activity-img">
                    <div class="activity-content">
                        <h3 class="activity-title">Semester Results Declaration</h3>
                        <p class="activity-date"><i class="fas fa-calendar-day"></i> December 20, 2025</p>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <footer class="site-footer">
        <div class="footer-container">
            <div class="footer-column">
                <h3 class="footer-title">Academic Portal</h3>
                <p class="footer-about">Empowering educational institutions with cutting-edge technology for academic management and student success since 2020.</p>
            </div>
            <div class="footer-column">
                <h3 class="footer-title">Quick Links</h3>
                <ul class="footer-links">
                    <li><a href="#"><i class="fas fa-calendar-alt"></i> Academic Calendar</a></li>
                    <li><a href="#"><i class="fas fa-book"></i> Course Catalog</a></li>
                    <li><a href="#"><i class="fas fa-chart-bar"></i> Performance Analytics</a></li>
                    <li><a href="#"><i class="fas fa-question-circle"></i> Help Center</a></li>
                </ul>
            </div>
            <div class="footer-column">
                <h3 class="footer-title">Contact Support</h3>
                <ul class="footer-links">
                    <li><i class="fas fa-envelope"></i> support@academicportal.edu</li>
                    <li><i class="fas fa-phone"></i> +1 (555) 123-4567</li>
                    <li><i class="fas fa-map-marker-alt"></i> Education Hub, Academic District</li>
                    <li><i class="fas fa-clock"></i> 24/7 Academic Support</li>
                </ul>
            </div>
        </div>
        <div class="footer-bottom">
            <p>&copy; 2025 Student Grade System. Championing Academic Excellence | ISO 27001 Certified</p>
        </div>
    </footer>

    <a href="#" class="back-to-top" id="backToTop">
        <i class="fas fa-chevron-up"></i>
    </a>

    <div class="notification" id="notification">
        <i class="fas fa-bell"></i>
        <span id="notificationText">Welcome to Academic Portal 2025!</span>
    </div>

    <script>
        document.addEventListener('DOMContentLoaded', () => {
            const loadingOverlay = document.getElementById('loadingOverlay');
            const backToTop = document.getElementById('backToTop');
            const notification = document.getElementById('notification');
            const currentTime = document.getElementById('timeDisplay');
            const statNumbers = document.querySelectorAll('.stat-number');

            function updateTime() {
                const now = new Date();
                currentTime.textContent = now.toLocaleTimeString([], { 
                    hour: '2-digit', 
                    minute: '2-digit',
                    hour12: true 
                });
            }

            function animateStats() {
                statNumbers.forEach(stat => {
                    const target = parseInt(stat.getAttribute('data-count'));
                    const duration = 2000;
                    const step = target / (duration / 16);
                    let current = 0;
                    
                    const timer = setInterval(() => {
                        current += step;
                        if (current >= target) {
                            current = target;
                            clearInterval(timer);
                        }
                        stat.textContent = Math.round(current) + (stat.getAttribute('data-count').includes('.') ? '.7' : '');
                    }, 16);
                });
            }

            function showNotification(message, duration = 3000) {
                document.getElementById('notificationText').textContent = message;
                notification.classList.add('show');
                setTimeout(() => {
                    notification.classList.remove('show');
                }, duration);
            }

            let hasLoaded = sessionStorage.getItem('pageLoaded');
            
            if (hasLoaded) {
                loadingOverlay.style.display = 'none';
                showNotification('Welcome back to Academic Portal!');
            } else {
                setTimeout(() => {
                    loadingOverlay.classList.add('hidden');
                    sessionStorage.setItem('pageLoaded', 'true');
                    showNotification('Academic Portal loaded successfully!');
                    animateStats();
                }, 1500);
            }

            updateTime();
            setInterval(updateTime, 1000);

            window.addEventListener('scroll', () => {
                if (window.pageYOffset > 300) {
                    backToTop.classList.add('visible');
                } else {
                    backToTop.classList.remove('visible');
                }
            });

            backToTop.addEventListener('click', (e) => {
                e.preventDefault();
                window.scrollTo({
                    top: 0,
                    behavior: 'smooth'
                });
            });

            const observerOptions = {
                threshold: 0.1,
                rootMargin: '0px 0px -50px 0px'
            };

            const observer = new IntersectionObserver((entries) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        entry.target.style.opacity = '1';
                        entry.target.style.transform = 'translateY(0)';
                    }
                });
            }, observerOptions);

            document.querySelectorAll('.feature-card, .activity-card, .stat-item').forEach(card => {
                card.style.opacity = '0';
                card.style.transform = 'translateY(20px)';
                card.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
                observer.observe(card);
            });

            document.querySelectorAll('.btn-login, .btn-register').forEach(button => {
                button.addEventListener('click', (e) => {
                    e.preventDefault();
                    const targetHref = button.getAttribute('href');
                    
                    loadingOverlay.classList.remove('hidden');
                    loadingOverlay.style.display = 'flex';
                    
                    button.style.transform = 'scale(0.95)';
                    setTimeout(() => {
                        button.style.transform = '';
                    }, 200);
                    
                    setTimeout(() => {
                        window.location.href = targetHref;
                    }, 800);
                });
            });

            document.querySelectorAll('.feature-card, .activity-card').forEach(card => {
                card.addEventListener('mouseenter', () => {
                    card.style.zIndex = '10';
                });
                
                card.addEventListener('mouseleave', () => {
                    card.style.zIndex = '1';
                });
            });

            window.addEventListener('unload', () => {
                sessionStorage.removeItem('pageLoaded');
            });
        });
    </script>
</body>
</html>