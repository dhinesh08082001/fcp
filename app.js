// app.js - Handles interactive elements and logic for FaceSecure App

document.addEventListener('DOMContentLoaded', () => {
    
    // Simulate Face Tracking & Detection Cycle
    const faceBox = document.querySelector('.face-box');
    const aiStats = document.querySelectorAll('.ai-stat');
    const scanLine = document.querySelector('.scan-line');
    
    // Animate the face box to simulate tracking
    setInterval(() => {
        const xOffset = Math.random() * 10 - 5; // -5 to +5 px
        const yOffset = Math.random() * 10 - 5;
        
        faceBox.style.transform = `translate(calc(-50% + ${xOffset}px), calc(-50% + ${yOffset}px))`;
    }, 1500);

    // Simulate occasional re-scanning/analysis and API interaction
    setInterval(() => {
        // Flash scanline more brightly
        scanLine.style.boxShadow = '0 0 25px rgba(14, 165, 233, 1)';
        
        setTimeout(() => {
            scanLine.style.boxShadow = '0 0 15px rgba(14, 165, 233, 1)';
        }, 300);
        
    }, 4000);

    // Simulated Force Capture Logic
    const captureBtn = document.getElementById('captureBtn');
    captureBtn.addEventListener('click', () => {
        captureBtn.innerHTML = '<i class="fa-solid fa-spinner fa-spin"></i> Processing...';
        captureBtn.disabled = true;

        // Simulate Java backend call via fetch to localhost API logic
        setTimeout(() => {
            showToast('API Request Sent to Java Backend: POST /api/v1/attendance/verify', 'info');
            
            setTimeout(() => {
                showToast('Face Match Confirmed. MySQL record created.', 'success');
                captureBtn.innerHTML = '<i class="fa-solid fa-camera"></i> Force Capture';
                captureBtn.disabled = false;
            }, 1000);
        }, 500);
    });

    // Custom Toast Notification System
    function showToast(message, type = 'info') {
        const container = document.getElementById('toastContainer');
        const toast = document.createElement('div');
        toast.className = 'toast';
        
        let icon = '<i class="fa-solid fa-info-circle text-primary"></i>';
        if (type === 'success') {
            toast.style.borderLeftColor = 'var(--success)';
            icon = '<i class="fa-solid fa-check-circle" style="color: var(--success)"></i>';
        } else if (type === 'warning' || type === 'error') {
            toast.style.borderLeftColor = 'var(--accent)';
            icon = '<i class="fa-solid fa-triangle-exclamation" style="color: var(--accent)"></i>';
        }

        toast.innerHTML = `
            ${icon}
            <div>
                <p style="font-size: 0.9rem; font-weight: 500;">${message}</p>
            </div>
        `;

        container.appendChild(toast);

        // Remove after 4 seconds
        setTimeout(() => {
            toast.style.animation = 'slideInRight 0.3s forwards reverse';
            setTimeout(() => toast.remove(), 300);
        }, 4000);
    }

    // Initial load message mimicking system bootup
    setTimeout(() => {
        showToast('System initialized. Emotion classifiers loaded.', 'success');
    }, 1000);
    
    // Nav interactions
    const navItems = document.querySelectorAll('.nav-item');
    navItems.forEach(item => {
        item.addEventListener('click', (e) => {
            e.preventDefault();
            navItems.forEach(n => n.classList.remove('active'));
            item.classList.add('active');
        });
    });
});
