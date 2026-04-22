<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LuxeStay Hotel &mdash; Luxury Redefined</title>
    <meta name="description" content="Book your dream stay at LuxeStay Hotel. Premium rooms, world-class amenities, unforgettable experiences.">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:wght@400;700&family=Inter:wght@300;400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        :root {
            --gold: #c9a84c;
            --gold-light: #e4c678;
            --dark: #0d0d0d;
            --dark2: #1a1a2e;
            --dark3: #16213e;
            --card-bg: rgba(255,255,255,0.05);
            --text: #f0ede8;
            --text-muted: #a09080;
            --radius: 16px;
        }
        html { scroll-behavior: smooth; }
        body { font-family: 'Inter', sans-serif; background: var(--dark); color: var(--text); overflow-x: hidden; }

        /* NAV */
        nav {
            position: fixed; top: 0; width: 100%; z-index: 100;
            display: flex; align-items: center; justify-content: space-between;
            padding: 1.2rem 4rem;
            background: rgba(13,13,13,0.7);
            backdrop-filter: blur(20px);
            border-bottom: 1px solid rgba(201,168,76,0.2);
            transition: all 0.3s;
        }
        .logo { font-family: 'Playfair Display', serif; font-size: 1.6rem; color: var(--gold); letter-spacing: 1px; }
        .logo span { color: var(--text); }
        .nav-links a { color: var(--text-muted); text-decoration: none; margin-left: 2rem; font-size: 0.9rem; font-weight: 500; transition: color 0.3s; }
        .nav-links a:hover { color: var(--gold); }
        .nav-btn {
            background: linear-gradient(135deg, var(--gold), var(--gold-light));
            color: var(--dark); border: none; padding: 0.6rem 1.5rem;
            border-radius: 50px; font-weight: 600; cursor: pointer;
            text-decoration: none; font-size: 0.9rem; transition: all 0.3s;
            box-shadow: 0 4px 15px rgba(201,168,76,0.3);
        }
        .nav-btn:hover { transform: translateY(-2px); box-shadow: 0 8px 25px rgba(201,168,76,0.5); }

        /* HERO */
        .hero {
            min-height: 100vh;
            background: linear-gradient(135deg, #0d0d0d 0%, #1a1a2e 50%, #0f3460 100%);
            display: flex; align-items: center; justify-content: center;
            text-align: center; position: relative; overflow: hidden;
            padding: 6rem 2rem 4rem;
        }
        .hero::before {
            content: '';
            position: absolute; inset: 0;
            background: radial-gradient(ellipse at 50% 50%, rgba(201,168,76,0.12) 0%, transparent 70%);
            animation: pulse 4s ease-in-out infinite alternate;
        }
        @keyframes pulse { from { opacity: 0.5; } to { opacity: 1; } }
        .hero-badge {
            display: inline-flex; align-items: center; gap: 0.5rem;
            background: rgba(201,168,76,0.15); border: 1px solid rgba(201,168,76,0.4);
            padding: 0.4rem 1rem; border-radius: 50px; font-size: 0.8rem;
            color: var(--gold); margin-bottom: 1.5rem; letter-spacing: 2px; text-transform: uppercase;
            animation: fadeDown 0.8s ease;
        }
        .hero h1 {
            font-family: 'Playfair Display', serif; font-size: clamp(3rem, 7vw, 6rem);
            line-height: 1.1; margin-bottom: 1.5rem; position: relative;
            animation: fadeUp 0.8s ease 0.2s both;
        }
        .hero h1 .accent { color: var(--gold); }
        .hero p {
            font-size: 1.1rem; color: var(--text-muted); max-width: 550px; margin: 0 auto 2.5rem;
            line-height: 1.8; animation: fadeUp 0.8s ease 0.4s both;
        }
        .hero-actions { display: flex; gap: 1rem; justify-content: center; flex-wrap: wrap; animation: fadeUp 0.8s ease 0.6s both; }
        .btn-primary {
            background: linear-gradient(135deg, var(--gold), var(--gold-light));
            color: var(--dark); padding: 0.9rem 2.5rem; border-radius: 50px;
            font-weight: 700; font-size: 1rem; text-decoration: none; border: none;
            cursor: pointer; transition: all 0.3s; box-shadow: 0 4px 20px rgba(201,168,76,0.4);
        }
        .btn-primary:hover { transform: translateY(-3px); box-shadow: 0 8px 30px rgba(201,168,76,0.6); }
        .btn-outline {
            background: transparent; color: var(--text);
            padding: 0.9rem 2.5rem; border-radius: 50px; font-weight: 600;
            font-size: 1rem; text-decoration: none; border: 1px solid rgba(255,255,255,0.3);
            cursor: pointer; transition: all 0.3s;
        }
        .btn-outline:hover { border-color: var(--gold); color: var(--gold); }
        .hero-stats {
            display: flex; gap: 3rem; justify-content: center; margin-top: 4rem;
            flex-wrap: wrap; animation: fadeUp 0.8s ease 0.8s both;
        }
        .stat { text-align: center; }
        .stat-num { font-family: 'Playfair Display', serif; font-size: 2.2rem; color: var(--gold); font-weight: 700; }
        .stat-label { font-size: 0.8rem; color: var(--text-muted); text-transform: uppercase; letter-spacing: 1px; margin-top: 0.2rem; }

        /* ROOMS SECTION */
        .section { padding: 6rem 4rem; }
        .section-header { text-align: center; margin-bottom: 4rem; }
        .section-badge {
            display: inline-block; background: rgba(201,168,76,0.12); border: 1px solid rgba(201,168,76,0.3);
            color: var(--gold); padding: 0.3rem 1rem; border-radius: 50px;
            font-size: 0.75rem; letter-spacing: 2px; text-transform: uppercase; margin-bottom: 1rem;
        }
        .section-title { font-family: 'Playfair Display', serif; font-size: clamp(2rem, 4vw, 3rem); margin-bottom: 1rem; }
        .section-desc { color: var(--text-muted); font-size: 1rem; max-width: 500px; margin: 0 auto; line-height: 1.8; }
        .rooms-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 2rem; max-width: 1200px; margin: 0 auto; }
        .room-card {
            background: linear-gradient(145deg, rgba(255,255,255,0.07), rgba(255,255,255,0.02));
            border: 1px solid rgba(255,255,255,0.08);
            border-radius: var(--radius); overflow: hidden;
            transition: all 0.4s; cursor: pointer;
        }
        .room-card:hover { transform: translateY(-8px); border-color: rgba(201,168,76,0.4); box-shadow: 0 20px 40px rgba(0,0,0,0.4); }
        .room-icon {
            height: 160px; display: flex; align-items: center; justify-content: center;
            font-size: 4rem;
            background: linear-gradient(135deg, rgba(201,168,76,0.15), rgba(201,168,76,0.05));
        }
        .room-body { padding: 1.5rem; }
        .room-type { font-family: 'Playfair Display', serif; font-size: 1.3rem; margin-bottom: 0.5rem; }
        .room-desc { color: var(--text-muted); font-size: 0.88rem; line-height: 1.6; margin-bottom: 1rem; }
        .room-amenities { display: flex; flex-wrap: wrap; gap: 0.4rem; margin-bottom: 1.2rem; }
        .amenity-tag {
            background: rgba(201,168,76,0.1); border: 1px solid rgba(201,168,76,0.2);
            color: var(--gold); padding: 0.2rem 0.6rem; border-radius: 50px; font-size: 0.72rem;
        }
        .room-footer { display: flex; align-items: center; justify-content: space-between; }
        .room-price { font-size: 1.4rem; font-weight: 700; color: var(--gold); }
        .room-price span { font-size: 0.8rem; color: var(--text-muted); font-weight: 400; }
        .btn-book {
            background: linear-gradient(135deg, var(--gold), var(--gold-light));
            color: var(--dark); padding: 0.5rem 1.2rem; border-radius: 50px;
            font-weight: 600; font-size: 0.85rem; text-decoration: none;
            transition: all 0.3s; border: none; cursor: pointer;
        }
        .btn-book:hover { transform: scale(1.05); }

        /* WHY US */
        .why-us { background: linear-gradient(135deg, var(--dark2), var(--dark3)); }
        .features-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 2rem; max-width: 1100px; margin: 0 auto; }
        .feature-card {
            text-align: center; padding: 2.5rem 1.5rem;
            background: rgba(255,255,255,0.04); border: 1px solid rgba(255,255,255,0.06);
            border-radius: var(--radius); transition: all 0.3s;
        }
        .feature-card:hover { border-color: rgba(201,168,76,0.3); transform: translateY(-4px); }
        .feature-icon {
            width: 70px; height: 70px; border-radius: 50%;
            background: linear-gradient(135deg, rgba(201,168,76,0.2), rgba(201,168,76,0.05));
            display: flex; align-items: center; justify-content: center;
            font-size: 1.8rem; margin: 0 auto 1.2rem;
            border: 1px solid rgba(201,168,76,0.3);
        }
        .feature-title { font-weight: 600; font-size: 1.05rem; margin-bottom: 0.5rem; }
        .feature-desc { color: var(--text-muted); font-size: 0.85rem; line-height: 1.6; }

        /* FOOTER */
        footer {
            background: rgba(0,0,0,0.5); border-top: 1px solid rgba(201,168,76,0.15);
            text-align: center; padding: 2rem;
            color: var(--text-muted); font-size: 0.85rem;
        }
        footer .footer-logo { font-family: 'Playfair Display', serif; font-size: 1.4rem; color: var(--gold); margin-bottom: 0.5rem; }

        @keyframes fadeUp { from { opacity: 0; transform: translateY(30px); } to { opacity: 1; transform: translateY(0); } }
        @keyframes fadeDown { from { opacity: 0; transform: translateY(-20px); } to { opacity: 1; transform: translateY(0); } }

        /* Floating orbs */
        .orb {
            position: absolute; border-radius: 50%; filter: blur(80px); opacity: 0.3; pointer-events: none;
        }
        .orb-1 { width: 400px; height: 400px; background: #c9a84c; top: -100px; right: -100px; animation: float 8s ease-in-out infinite; }
        .orb-2 { width: 300px; height: 300px; background: #0f3460; bottom: -50px; left: -50px; animation: float 6s ease-in-out infinite reverse; }
        @keyframes float { 0%,100% { transform: translate(0,0); } 50% { transform: translate(30px,-30px); } }

        @media(max-width:768px) { nav { padding: 1rem 1.5rem; } .nav-links { display: none; } .section { padding: 4rem 1.5rem; } }
    </style>
</head>
<body>

<!-- NAV -->
<nav id="main-nav">
    <div class="logo">Luxe<span>Stay</span></div>
    <div class="nav-links">
        <a href="#rooms">Rooms</a>
        <a href="#amenities">Amenities</a>
        <a href="${pageContext.request.contextPath}/booking">Manage Bookings</a>
    </div>
    <a href="${pageContext.request.contextPath}/booking?action=new" class="nav-btn">
        <i class="fas fa-calendar-check"></i> Book Now
    </a>
</nav>

<!-- HERO -->
<section class="hero">
    <div class="orb orb-1"></div>
    <div class="orb orb-2"></div>
    <div style="position:relative; z-index:1;">
        <div class="hero-badge"><i class="fas fa-star"></i> 5-Star Luxury Experience</div>
        <h1>Where Luxury<br>Meets <span class="accent">Comfort</span></h1>
        <p>Experience world-class hospitality with breathtaking views, premium amenities, and personalized service that makes every stay unforgettable.</p>
        <div class="hero-actions">
            <a href="${pageContext.request.contextPath}/booking?action=new" class="btn-primary">
                <i class="fas fa-calendar-plus"></i> Book Your Stay
            </a>
            <a href="${pageContext.request.contextPath}/booking" class="btn-outline">
                <i class="fas fa-th-list"></i> View All Bookings
            </a>
        </div>
        <div class="hero-stats">
            <div class="stat"><div class="stat-num">500+</div><div class="stat-label">Happy Guests</div></div>
            <div class="stat"><div class="stat-num">50+</div><div class="stat-label">Premium Rooms</div></div>
            <div class="stat"><div class="stat-num">5★</div><div class="stat-label">Rating</div></div>
            <div class="stat"><div class="stat-num">24/7</div><div class="stat-label">Concierge</div></div>
        </div>
    </div>
</section>

<!-- ROOMS -->
<section class="section" id="rooms">
    <div class="section-header">
        <div class="section-badge">Our Accommodations</div>
        <h2 class="section-title">Choose Your Perfect Room</h2>
        <p class="section-desc">From cozy singles to presidential suites — every room crafted with elegance and your comfort in mind.</p>
    </div>
    <div class="rooms-grid">
        <div class="room-card">
            <div class="room-icon">🛏️</div>
            <div class="room-body">
                <div class="room-type">Single Room</div>
                <div class="room-desc">Cozy and stylish single room perfect for solo travelers seeking comfort.</div>
                <div class="room-amenities">
                    <span class="amenity-tag">WiFi</span><span class="amenity-tag">AC</span><span class="amenity-tag">TV</span>
                </div>
                <div class="room-footer">
                    <div class="room-price">₹2,999 <span>/ night</span></div>
                    <a href="${pageContext.request.contextPath}/booking?action=new" class="btn-book">Book Now</a>
                </div>
            </div>
        </div>
        <div class="room-card">
            <div class="room-icon">🛎️</div>
            <div class="room-body">
                <div class="room-type">Double Room</div>
                <div class="room-desc">Spacious double room with a balcony and stunning garden or city views.</div>
                <div class="room-amenities">
                    <span class="amenity-tag">WiFi</span><span class="amenity-tag">AC</span><span class="amenity-tag">Balcony</span><span class="amenity-tag">Mini-bar</span>
                </div>
                <div class="room-footer">
                    <div class="room-price">₹4,999 <span>/ night</span></div>
                    <a href="${pageContext.request.contextPath}/booking?action=new" class="btn-book">Book Now</a>
                </div>
            </div>
        </div>
        <div class="room-card">
            <div class="room-icon">✨</div>
            <div class="room-body">
                <div class="room-type">Deluxe Room</div>
                <div class="room-desc">Premium deluxe room with panoramic views, jacuzzi, and smart amenities.</div>
                <div class="room-amenities">
                    <span class="amenity-tag">Smart TV</span><span class="amenity-tag">Jacuzzi</span><span class="amenity-tag">Mini-bar</span>
                </div>
                <div class="room-footer">
                    <div class="room-price">₹7,999 <span>/ night</span></div>
                    <a href="${pageContext.request.contextPath}/booking?action=new" class="btn-book">Book Now</a>
                </div>
            </div>
        </div>
        <div class="room-card">
            <div class="room-icon">👑</div>
            <div class="room-body">
                <div class="room-type">Suite</div>
                <div class="room-desc">Luxurious suite with a full living room, kitchen, and butler service.</div>
                <div class="room-amenities">
                    <span class="amenity-tag">Full Kitchen</span><span class="amenity-tag">Jacuzzi</span><span class="amenity-tag">Lounge</span>
                </div>
                <div class="room-footer">
                    <div class="room-price">₹14,999 <span>/ night</span></div>
                    <a href="${pageContext.request.contextPath}/booking?action=new" class="btn-book">Book Now</a>
                </div>
            </div>
        </div>
        <div class="room-card">
            <div class="room-icon">🏛️</div>
            <div class="room-body">
                <div class="room-type">Presidential Suite</div>
                <div class="room-desc">The pinnacle of luxury. Private pool, butler, and unmatched elegance.</div>
                <div class="room-amenities">
                    <span class="amenity-tag">Private Pool</span><span class="amenity-tag">Butler</span><span class="amenity-tag">Penthouse</span>
                </div>
                <div class="room-footer">
                    <div class="room-price">₹29,999 <span>/ night</span></div>
                    <a href="${pageContext.request.contextPath}/booking?action=new" class="btn-book">Book Now</a>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- WHY US -->
<section class="section why-us" id="amenities">
    <div class="section-header">
        <div class="section-badge">Why Choose Us</div>
        <h2 class="section-title">A Stay Beyond Expectations</h2>
    </div>
    <div class="features-grid">
        <div class="feature-card">
            <div class="feature-icon">🍽️</div>
            <div class="feature-title">Fine Dining</div>
            <div class="feature-desc">World-class multi-cuisine restaurant open 24/7 with personal chef on request.</div>
        </div>
        <div class="feature-card">
            <div class="feature-icon">💆</div>
            <div class="feature-title">Luxury Spa</div>
            <div class="feature-desc">Full-service spa with Ayurvedic treatments, sauna, and wellness programs.</div>
        </div>
        <div class="feature-card">
            <div class="feature-icon">🏊</div>
            <div class="feature-title">Infinity Pool</div>
            <div class="feature-desc">Rooftop infinity pool with panoramic city views open from 6 AM to 10 PM.</div>
        </div>
        <div class="feature-card">
            <div class="feature-icon">🔒</div>
            <div class="feature-title">24/7 Security</div>
            <div class="feature-desc">Round-the-clock security with CCTV surveillance and trained personnel.</div>
        </div>
        <div class="feature-card">
            <div class="feature-icon">🚗</div>
            <div class="feature-title">Valet Parking</div>
            <div class="feature-desc">Complimentary valet parking with secured underground parking facility.</div>
        </div>
        <div class="feature-card">
            <div class="feature-icon">🛎️</div>
            <div class="feature-title">Concierge</div>
            <div class="feature-desc">Personal concierge service for all your travel, dining, and entertainment needs.</div>
        </div>
    </div>
</section>

<!-- FOOTER -->
<footer>
    <div class="footer-logo">LuxeStay</div>
    <p>&copy; 2026 LuxeStay Hotel. Built with JSP &amp; JDBC. All Rights Reserved.</p>
</footer>

<script>
    // Navbar scroll effect
    window.addEventListener('scroll', () => {
        const nav = document.getElementById('main-nav');
        if (window.scrollY > 50) {
            nav.style.background = 'rgba(13,13,13,0.95)';
        } else {
            nav.style.background = 'rgba(13,13,13,0.7)';
        }
    });
</script>
</body>
</html>
