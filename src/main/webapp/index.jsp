<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Contact Hub | Dashboard</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="dashboard-page">

<div class="dashboard-layout">

    <!-- SIDEBAR -->
    <aside class="sidebar">

        <div class="brand">
            <div class="brand-icon">✦</div>
            <div>
                <h2>Contact Hub</h2>
                <span>Manage • Connect • Grow</span>
            </div>
        </div>

        <div class="sidebar-label">MENU</div>

        <nav class="sidebar-nav">
            <a href="${pageContext.request.contextPath}/index.jsp"
                class="nav-link active">
                <span>⌂</span> Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/ListContactServlet"
                class="nav-link">
                <span>♧</span> My Contacts
            </a>

            <a href="${pageContext.request.contextPath}/add-contact.jsp"
                class="nav-link">
                <span>＋</span> Add Contact
            </a>
        </nav>

        <div class="sidebar-bottom">
            <div class="sidebar-note">
                <span class="note-icon">✧</span>
                <p>Keep your connections close and your memories organized.</p>
            </div>

            <a href="${pageContext.request.contextPath}/LogoutServlet"
                class="nav-link logout-link">
                <span>↪</span> Logout
            </a>
        </div>

    </aside>


    <!-- MAIN CONTENT -->
    <main class="main-content">

        <!-- TOP BAR -->
        <header class="topbar">

            <div>
                <span class="topbar-caption">YOUR PERSONAL SPACE</span>
                <h3>Dashboard</h3>
            </div>

            <div class="user-profile">
                <div class="user-avatar">✦</div>
                <div>
                    <span class="profile-caption">Welcome back,</span>
                    <strong>${sessionScope.user.name}</strong>
                </div>
            </div>

        </header>


        <!-- WELCOME BANNER -->
        <section class="welcome-banner">

            <div class="welcome-content">
                <span class="welcome-tag">✧ YOUR CONNECTIONS MATTER</span>

                <h1>Every connection<br>has a story.</h1>

                <p>
                    Organize your world, manage your contacts
                    and stay connected with the people who matter.
                </p>

                <a href="${pageContext.request.contextPath}/add-contact.jsp"
                    class="primary-button">
                    + Add New Contact
                    <span>→</span>
                </a>
            </div>

            <div class="welcome-art">
                <div class="orbit orbit-one"></div>
                <div class="orbit orbit-two"></div>
                <div class="floating-card card-one">♧</div>
                <div class="floating-card card-two">✉</div>
                <div class="hero-symbol">✦</div>
                <div class="hero-caption">Stay Connected</div>
            </div>

        </section>


        <!-- SECTION TITLE -->
        <section class="section-heading">
            <div>
                <span class="section-caption">YOUR WORKSPACE</span>
                <h2>What would you like to do?</h2>
            </div>
            <span class="heading-decoration">✧</span>
        </section>


        <!-- ACTION CARDS -->
        <section class="action-grid">

            <a href="${pageContext.request.contextPath}/ListContactServlet"
                class="action-card purple-card">

                <div class="action-icon">♧</div>
                <span class="card-small-label">YOUR COLLECTION</span>
                <h3>View Contacts</h3>
                <p>Explore and manage all your saved personal and business contacts.</p>
                <span class="card-arrow">Explore contacts →</span>

            </a>


            <a href="${pageContext.request.contextPath}/add-contact.jsp"
                class="action-card blue-card">

                <div class="action-icon">＋</div>
                <span class="card-small-label">GROW YOUR NETWORK</span>
                <h3>Add New Contact</h3>
                <p>Save a new connection with their name, phone, email and details.</p>
                <span class="card-arrow">Create contact →</span>

            </a>


            <a href="${pageContext.request.contextPath}/ListContactServlet"
                class="action-card pink-card">

                <div class="action-icon">⌕</div>
                <span class="card-small-label">FIND SOMEONE</span>
                <h3>Find Contacts</h3>
                <p>Open your contact collection and find the person you need.</p>
                <span class="card-arrow">Browse contacts →</span>

            </a>

        </section>


        <!-- BOTTOM SECTION -->
        <section class="bottom-panel">

            <div>
                <span class="section-caption">A LITTLE REMINDER</span>
                <h2>Good connections make life better.</h2>
                <p>
                    Keep your contact details updated and
                    make every connection count.
                </p>
            </div>

            <div class="bottom-decoration">✧</div>

        </section>

        <footer class="dashboard-footer">
            Made with ♡ for better connections
        </footer>

    </main>

</div>

</body>
</html>
