//// Global variables
//let currentUser = null;
//let authToken = localStorage.getItem('authToken');
//
//// API Base URL
//const API_BASE_URL = 'http://localhost:9091/api';
//
//// DOM Elements
//const loginModal = document.getElementById('login-modal');
//const registerModal = document.getElementById('register-modal');
//const loginLink = document.getElementById('login-link');
//const registerLink = document.getElementById('register-link');
//const navMenu = document.getElementById('nav-menu');
//const navToggle = document.getElementById('nav-toggle');
//
//// Initialize the application
//document.addEventListener('DOMContentLoaded', function() {
//    initializeApp();
//    setupEventListeners();
//    loadFeaturedBooks();
//});
//
//// Initialize application
//function initializeApp() {
//    if (authToken) {
//        // Verify token and load user data
//        verifyToken();
//    } else {
//        // Try to load user from localStorage for immediate navbar update
//        const storedUser = localStorage.getItem('user');
//        if (storedUser) {
//            currentUser = JSON.parse(storedUser);
//        }
//    }
//    updateNavigation();
//}
//
//// Setup event listeners
//function setupEventListeners() {
//    // Modal controls
//    loginLink.addEventListener('click', () => showModal(loginModal));
//    registerLink.addEventListener('click', () => showModal(registerModal));
//
//    // Close modals
//    document.querySelectorAll('.close').forEach(closeBtn => {
//        closeBtn.addEventListener('click', (e) => {
//            e.target.closest('.modal').style.display = 'none';
//        });
//    });
//
//    // Close modal when clicking outside
//    window.addEventListener('click', (e) => {
//        if (e.target.classList.contains('modal')) {
//            e.target.style.display = 'none';
//        }
//    });
//
//    // Form submissions
//    document.getElementById('login-form').addEventListener('submit', handleLogin);
//    document.getElementById('register-form').addEventListener('submit', handleRegister);
//
//    // Mobile navigation
//    navToggle.addEventListener('click', toggleMobileMenu);
//
//    // Search functionality
//    document.getElementById('search-input').addEventListener('keypress', (e) => {
//        if (e.key === 'Enter') {
//            searchBooks();
//        }
//    });
//}
//
//// Navigation functions
//function updateNavigation() {
//    // Remove existing user menu if any
//    const existingUserMenu = navMenu.querySelector('.user-menu');
//    if (existingUserMenu) {
//        navMenu.removeChild(existingUserMenu);
//    }
//
//    if (currentUser) {
//        loginLink.style.display = 'none';
//        registerLink.style.display = 'none';
//
//        // Add user menu
//        const userMenu = document.createElement('div');
//        userMenu.className = 'nav-link user-menu';
//        userMenu.innerHTML = `
//            <span>Welcome, ${currentUser.firstName}</span>
//            <button onclick="logout()" class="btn btn-secondary" style="margin-left: 10px;">Logout</button>
//        `;
//        navMenu.appendChild(userMenu);
//    } else {
//        loginLink.style.display = 'inline';
//        registerLink.style.display = 'inline';
//    }
//}
//
//function toggleMobileMenu() {
//    navMenu.classList.toggle('active');
//}
//
//// Modal functions
//function showModal(modal) {
//    modal.style.display = 'block';
//}
//
//// Authentication functions
//async function handleLogin(e) {
//    e.preventDefault();
//
//    const username = document.getElementById('login-username').value;
//    const password = document.getElementById('login-password').value;
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/auth/login`, {
//            method: 'POST',
//            headers: {
//                'Content-Type': 'application/json',
//            },
//            body: JSON.stringify({ username, password })
//        });
//
//        if (response.ok) {
//            const data = await response.json();
//            authToken = data.token;
//            currentUser = {
//                username: data.username,
//                role: data.role,
//                fullName: data.fullName
//            };
//            currentUser.firstName = currentUser.fullName ? currentUser.fullName.split(' ')[0] : 'User';
//
//            localStorage.setItem('authToken', authToken);
//            localStorage.setItem('user', JSON.stringify(currentUser));
//
//            loginModal.style.display = 'none';
//            updateNavigation();
//            showMessage('Login successful!', 'success');
//
//            // Reload user-specific data
//            loadUserData();
//        } else {
//            const error = await response.text();
//            showMessage('Login failed: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Login failed: ' + error.message, 'error');
//    }
//}
//
//async function handleRegister(e) {
//    e.preventDefault();
//
//    const formData = {
//        username: document.getElementById('register-username').value,
//        email: document.getElementById('register-email').value,
//        password: document.getElementById('register-password').value,
//        firstName: document.getElementById('register-firstname').value,
//        lastName: document.getElementById('register-lastname').value,
//        role: document.getElementById('register-role').value
//    };
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/auth/register`, {
//            method: 'POST',
//            headers: {
//                'Content-Type': 'application/json',
//            },
//            body: JSON.stringify(formData)
//        });
//
//        if (response.ok) {
//            const data = await response.json();
//            authToken = data.token;
//            currentUser = {
//                username: data.username,
//                role: data.role,
//                fullName: data.fullName
//            };
//            currentUser.firstName = currentUser.fullName ? currentUser.fullName.split(' ')[0] : 'User';
//
//            localStorage.setItem('authToken', authToken);
//            localStorage.setItem('user', JSON.stringify(currentUser));
//
//            registerModal.style.display = 'none';
//            updateNavigation();
//            showMessage('Registration successful!', 'success');
//
//            // Reload user-specific data
//            loadUserData();
//        } else {
//            const error = await response.text();
//            showMessage('Registration failed: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Registration failed: ' + error.message, 'error');
//    }
//}
//
//function logout() {
//    localStorage.removeItem('authToken');
//    localStorage.removeItem('user');
//    authToken = null;
//    currentUser = null;
//    updateNavigation();
//    showMessage('Logged out successfully', 'success');
//
//    // Clear user-specific data
//    clearUserData();
//}
//
//async function verifyToken() {
//    try {
//        const response = await fetch(`${API_BASE_URL}/auth/users/me`, {
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            currentUser = await response.json();
//            currentUser.firstName = currentUser.fullName ? currentUser.fullName.split(' ')[0] : 'User';
//            updateNavigation();
//            loadUserData();
//        } else {
//            logout();
//        }
//    } catch (error) {
//        logout();
//    }
//}
//
//// Book functions
//async function loadFeaturedBooks() {
//    const booksGrid = document.getElementById('books-grid');
//    booksGrid.innerHTML = '<div class="loading"><div class="spinner"></div></div>';
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/books`);
//        if (response.ok) {
//            const books = await response.json();
//            displayBooks(books.slice(0, 6), booksGrid); // Show first 6 books
//        } else {
//            booksGrid.innerHTML = '<p>Failed to load books</p>';
//        }
//    } catch (error) {
//        booksGrid.innerHTML = '<p>Failed to load books</p>';
//    }
//}
//
//async function searchBooks() {
//    const searchInput = document.getElementById('search-input').value;
//    const subjectFilter = document.getElementById('filter-subject').value;
//    const availabilityFilter = document.getElementById('filter-availability').value;
//    const searchResults = document.getElementById('search-results');
//
//    if (!searchInput.trim()) {
//        showMessage('Please enter a search term', 'error');
//        return;
//    }
//
//    searchResults.innerHTML = '<div class="loading"><div class="spinner"></div></div>';
//
//    try {
//        let url = `${API_BASE_URL}/books/search?query=${encodeURIComponent(searchInput)}`;
//
//        const response = await fetch(url);
//        if (response.ok) {
//            const data = await response.json();
//            let books = data.content || data;
//
//            // Apply filters
//            if (subjectFilter) {
//                books = books.filter(book => book.subject === subjectFilter);
//            }
//            if (availabilityFilter === 'available') {
//                books = books.filter(book => book.availableCopies > 0);
//            }
//
//            displayBooks(books, searchResults);
//        } else {
//            searchResults.innerHTML = '<p>Search failed</p>';
//        }
//    } catch (error) {
//        searchResults.innerHTML = '<p>Search failed</p>';
//    }
//}
//
//function displayBooks(books, container) {
//    if (books.length === 0) {
//        container.innerHTML = '<p>No books found</p>';
//        return;
//    }
//
//    container.innerHTML = books.map(book => `
//        <div class="book-card">
//            <h3>${book.title}</h3>
//            <p><strong>Author:</strong> ${book.author}</p>
//            <p><strong>Subject:</strong> ${book.subject}</p>
//            <p><strong>Available:</strong> ${book.availableCopies}/${book.totalCopies}</p>
//            <p><strong>ISBN:</strong> ${book.isbn}</p>
//            ${book.averageRating ? `<p><strong>Rating:</strong> <span class="rating">${'★'.repeat(Math.round(book.averageRating))}</span> (${book.averageRating.toFixed(1)})</p>` : ''}
//            <div class="book-actions">
//                ${book.availableCopies > 0 ?
//                    `<button class="btn btn-primary" onclick="borrowBook('${book.id}')">Borrow</button>` :
//                    `<button class="btn btn-secondary" onclick="reserveBook('${book.id}')">Reserve</button>`
//                }
//                <button class="btn btn-secondary" onclick="viewBookDetails('${book.id}')">Details</button>
//            </div>
//        </div>
//    `).join('');
//}
//
//// Transaction functions
//async function borrowBook(bookId) {
//    if (!currentUser) {
//        showMessage('Please login to borrow books', 'error');
//        return;
//    }
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/transactions/borrow?userId=${currentUser.id}&bookId=${bookId}`, {
//            method: 'POST',
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            showMessage('Book borrowed successfully!', 'success');
//            loadUserData();
//            loadFeaturedBooks(); // Refresh book availability
//        } else {
//            const error = await response.text();
//            showMessage('Failed to borrow book: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Failed to borrow book: ' + error.message, 'error');
//    }
//}
//
//async function reserveBook(bookId) {
//    if (!currentUser) {
//        showMessage('Please login to reserve books', 'error');
//        return;
//    }
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/transactions/reserve?userId=${currentUser.id}&bookId=${bookId}`, {
//            method: 'POST',
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            showMessage('Book reserved successfully!', 'success');
//            loadUserData();
//        } else {
//            const error = await response.text();
//            showMessage('Failed to reserve book: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Failed to reserve book: ' + error.message, 'error');
//    }
//}
//
//async function returnBook(bookId) {
//    if (!currentUser) {
//        showMessage('Please login to return books', 'error');
//        return;
//    }
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/transactions/return?userId=${currentUser.id}&bookId=${bookId}`, {
//            method: 'POST',
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            showMessage('Book returned successfully!', 'success');
//            loadUserData();
//            loadFeaturedBooks(); // Refresh book availability
//        } else {
//            const error = await response.text();
//            showMessage('Failed to return book: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Failed to return book: ' + error.message, 'error');
//    }
//}
//
//async function renewBook(bookId) {
//    if (!currentUser) {
//        showMessage('Please login to renew books', 'error');
//        return;
//    }
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/transactions/renew?userId=${currentUser.id}&bookId=${bookId}`, {
//            method: 'POST',
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            showMessage('Book renewed successfully!', 'success');
//            loadUserData();
//        } else {
//            const error = await response.text();
//            showMessage('Failed to renew book: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Failed to renew book: ' + error.message, 'error');
//    }
//}
//
//// User data functions
//async function loadUserData() {
//    if (!currentUser) return;
//
//    try {
//        // Load borrowed books
//        const borrowedResponse = await fetch(`${API_BASE_URL}/transactions/user/${currentUser.id}/borrowed`, {
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (borrowedResponse.ok) {
//            const borrowedBooks = await borrowedResponse.json();
//            displayTransactions(borrowedBooks, 'borrowed-books');
//        }
//
//        // Load reserved books
//        const reservedResponse = await fetch(`${API_BASE_URL}/transactions/user/${currentUser.id}/reserved`, {
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (reservedResponse.ok) {
//            const reservedBooks = await reservedResponse.json();
//            displayTransactions(reservedBooks, 'reserved-books');
//        }
//
//        // Load borrowing history
//        const historyResponse = await fetch(`${API_BASE_URL}/transactions/user/${currentUser.id}`, {
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (historyResponse.ok) {
//            const history = await historyResponse.json();
//            displayTransactions(history, 'borrowing-history');
//        }
//
//        // Load fines
//        const finesResponse = await fetch(`${API_BASE_URL}/transactions/fines/user/${currentUser.id}`, {
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (finesResponse.ok) {
//            const fines = await finesResponse.json();
//            displayFines(fines);
//        }
//
//    } catch (error) {
//        console.error('Failed to load user data:', error);
//    }
//}
//
//function displayTransactions(transactions, containerId) {
//    const container = document.getElementById(containerId);
//
//    if (transactions.length === 0) {
//        container.innerHTML = '<p>No transactions found</p>';
//        return;
//    }
//
//    container.innerHTML = transactions.map(transaction => `
//        <div class="transaction-item">
//            <h4>${transaction.bookTitle}</h4>
//            <p><strong>ISBN:</strong> ${transaction.bookIsbn}</p>
//            <p><strong>Borrowed:</strong> ${new Date(transaction.transactionDate).toLocaleDateString()}</p>
//            <p><strong>Due:</strong> ${new Date(transaction.dueDate).toLocaleDateString()}</p>
//            <p><strong>Status:</strong> <span class="status-badge status-${transaction.status.toLowerCase()}">${transaction.status}</span></p>
//            ${transaction.fineAmount > 0 ? `<p><strong>Fine:</strong> $${transaction.fineAmount.toFixed(2)}</p>` : ''}
//            <div class="book-actions">
//                ${transaction.transactionType === 'BORROW' && transaction.status === 'ACTIVE' ?
//                    `<button class="btn btn-primary" onclick="returnBook('${transaction.bookId}')">Return</button>
//                     <button class="btn btn-secondary" onclick="renewBook('${transaction.bookId}')">Renew</button>` : ''
//                }
//                ${transaction.transactionType === 'RESERVE' ?
//                    `<button class="btn btn-secondary" onclick="cancelReservation('${transaction.bookId}')">Cancel Reservation</button>` : ''
//                }
//            </div>
//        </div>
//    `).join('');
//}
//
//function displayFines(fines) {
//    const container = document.getElementById('fines-list');
//
//    if (fines.length === 0) {
//        container.innerHTML = '<p>No fines found</p>';
//        return;
//    }
//
//    container.innerHTML = fines.map(fine => `
//        <div class="fine-item">
//            <h4>${fine.bookTitle}</h4>
//            <p><strong>Amount:</strong> $${fine.fineAmount.toFixed(2)}</p>
//            <p><strong>Due Date:</strong> ${new Date(fine.dueDate).toLocaleDateString()}</p>
//            <p><strong>Status:</strong> ${fine.finePaid ? 'Paid' : 'Unpaid'}</p>
//            ${!fine.finePaid ? `<button class="btn btn-primary" onclick="payFine('${fine.id}', ${fine.fineAmount})">Pay Fine</button>` : ''}
//        </div>
//    `).join('');
//}
//
//function clearUserData() {
//    document.getElementById('borrowed-books').innerHTML = '';
//    document.getElementById('reserved-books').innerHTML = '';
//    document.getElementById('borrowing-history').innerHTML = '';
//    document.getElementById('fines-list').innerHTML = '';
//}
//
//// Tab functions
//function showTab(tabName) {
//    // Hide all tab contents
//    document.querySelectorAll('.tab-content').forEach(tab => {
//        tab.style.display = 'none';
//    });
//
//    // Remove active class from all tab buttons
//    document.querySelectorAll('.tab-btn').forEach(btn => {
//        btn.classList.remove('active');
//    });
//
//    // Show selected tab content
//    document.getElementById(tabName + '-tab').style.display = 'block';
//
//    // Add active class to clicked button
//    event.target.classList.add('active');
//}
//
//// Utility functions
//function showMessage(message, type) {
//    const messageDiv = document.createElement('div');
//    messageDiv.className = `message ${type}`;
//    messageDiv.textContent = message;
//
//    document.body.appendChild(messageDiv);
//
//    setTimeout(() => {
//        messageDiv.remove();
//    }, 5000);
//}
//
//function scrollToSection(sectionId) {
//    document.getElementById(sectionId).scrollIntoView({
//        behavior: 'smooth'
//    });
//}
//
//function viewBookDetails(bookId) {
//    // This could open a modal with detailed book information
//    showMessage('Book details feature coming soon!', 'success');
//}
//
//async function cancelReservation(bookId) {
//    if (!currentUser) {
//        showMessage('Please login to cancel reservations', 'error');
//        return;
//    }
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/transactions/reserve/cancel?userId=${currentUser.id}&bookId=${bookId}`, {
//            method: 'POST',
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            showMessage('Reservation cancelled successfully!', 'success');
//            loadUserData();
//        } else {
//            const error = await response.text();
//            showMessage('Failed to cancel reservation: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Failed to cancel reservation: ' + error.message, 'error');
//    }
//}
//
//async function payFine(transactionId, amount) {
//    if (!currentUser) {
//        showMessage('Please login to pay fines', 'error');
//        return;
//    }
//
//    try {
//        const response = await fetch(`${API_BASE_URL}/transactions/fines/pay/${transactionId}?amount=${amount}`, {
//            method: 'POST',
//            headers: {
//                'Authorization': `Bearer ${authToken}`
//            }
//        });
//
//        if (response.ok) {
//            showMessage('Fine paid successfully!', 'success');
//            loadUserData();
//        } else {
//            const error = await response.text();
//            showMessage('Failed to pay fine: ' + error, 'error');
//        }
//    } catch (error) {
//        showMessage('Failed to pay fine: ' + error.message, 'error');
//    }
//}