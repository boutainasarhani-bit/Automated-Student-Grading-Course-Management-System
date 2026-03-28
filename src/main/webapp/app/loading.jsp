<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<style type="text/css">
    :root {
        --primary: #009688 !important;       
        --border-light: #e0e0e0 !important; 
    }

    .loading-overlay {
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background-color: #ffffff;
        display: flex;
        align-items: center;
        justify-content: center;
        z-index: 99999 !important
        opacity: 0;
        visibility: hidden;
        transition: opacity 0.2s ease-in, visibility 0.2s ease-in, background-color 0.2s ease-in;
        backdrop-filter: blur(8px); 
        pointer-events: all !important; 
    }

    .loading-overlay.active {
        opacity: 1;
        visibility: visible;
        background-color: rgba(255, 255, 255, 0.98);
    }

    .loading-spinner {
        width: 60px;
        height: 60px;
        border: 6px solid var(--border-light);
        border-top: 6px solid var(--primary);
        border-radius: 50%;
        animation: spin 1s linear infinite;
        box-shadow: 0 0 20px rgba(0, 0, 0, 0.15);
    }

    @keyframes spin {
        0% { transform: rotate(0deg); }
        100% { transform: rotate(360deg); }
    }

    .loading-state {
        overflow: hidden !important;
        pointer-events: none !important;
    }

    .loading-state * {
        cursor: wait !important;
    }
</style>

<div class="loading-overlay active" id="globalLoadingOverlay">
    <div class="loading-spinner"></div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', () => {
        const loadingOverlay = document.getElementById('globalLoadingOverlay');
        const body = document.body;

        if (!loadingOverlay) {
            console.error('Loading overlay element not found!');
            return;
        }

        const SPINNER_DURATION = 1500; 
        const MAX_SAFETY_TIME = 5000;  

    
        function showSpinner() {
            loadingOverlay.classList.add('active');
            body.classList.add('loading-state');
            loadingOverlay.style.opacity = "1";
            loadingOverlay.style.visibility = "visible";
            loadingOverlay.style.zIndex = "99999";
        }

        function hideSpinner() {
            setTimeout(() => {
                loadingOverlay.classList.remove('active');
                body.classList.remove('loading-state');
                loadingOverlay.style.opacity = "0";
                loadingOverlay.style.visibility = "hidden";
            }, SPINNER_DURATION);
        }

        showSpinner(); 
        hideSpinner();

        setTimeout(() => {
            loadingOverlay.classList.remove('active');
            body.classList.remove('loading-state');
        }, MAX_SAFETY_TIME);

        document.querySelectorAll('a[href]').forEach(link => {
            const href = link.getAttribute('href');
            if (href.startsWith('#') || href.startsWith('javascript:') || href.includes('mailto:') || href.includes('tel:')) {
                return;
            }

            link.addEventListener('click', (e) => {
                e.preventDefault(); 
                showSpinner(); 
                
                setTimeout(() => {
                    window.location.href = href;
                }, SPINNER_DURATION);
            });
        });

        document.querySelectorAll('form').forEach(form => {
            form.addEventListener('submit', (e) => {
                e.preventDefault(); 
                showSpinner(); 
                
                setTimeout(() => {
                    form.submit(); 
                    hideSpinner(); 
                }, SPINNER_DURATION);
            });
        });

        document.querySelectorAll('button').forEach(button => {
            const onclick = button.getAttribute('onclick');
            if (onclick && (onclick.includes('location') || onclick.includes('href'))) {
                button.addEventListener('click', (e) => {
                    e.preventDefault(); 
                    showSpinner(); 
                    
                    setTimeout(() => {
                        try {
                            eval(onclick); 
                        } catch (err) {
                            console.error('Button error:', err);
                        }
                    }, 100); 
                    
                    hideSpinner();
                });
            }
        });

        window.addEventListener('popstate', () => {
            showSpinner(); 
            hideSpinner(); 
        });

        window.addEventListener('load', () => {
            setTimeout(() => {
                loadingOverlay.classList.remove('active');
                body.classList.remove('loading-state');
            }, 500);
        });
    });
</script>