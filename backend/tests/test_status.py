from fastapi.testclient import TestClient
from app.main import app
client = TestClient(app)

def test_health_probe():
    r = client.get("/healthz")
    assert r.status_code == 200 and r.json()["status"] == "ok"

def test_status_is_honest_about_unconfigured_features():
    r = client.get("/api/v1/status")
    assert r.status_code == 200
    features = r.json()["features"]
    assert features["music_generation"] == "not_configured"
    assert features["voice_training_or_conversion"] == "not_configured"
    assert features["authentication"] == "not_configured"
