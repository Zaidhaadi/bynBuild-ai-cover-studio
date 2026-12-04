"""Foundation status API; it intentionally makes no claims about unconfigured integrations."""
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic_settings import BaseSettings, SettingsConfigDict

class Settings(BaseSettings):
    app_name: str = "AI COVER STUDIO API"
    environment: str = "development"
    allowed_origins: str = ""
    model_config = SettingsConfigDict(env_file=".env", extra="ignore")

settings = Settings()
app = FastAPI(title=settings.app_name, version="0.1.0", description="Foundation API; external providers are not configured.")
origins = [x.strip() for x in settings.allowed_origins.split(",") if x.strip()]
if origins:
    app.add_middleware(CORSMiddleware, allow_origins=origins, allow_credentials=True,
                       allow_methods=["GET", "POST", "DELETE"],
                       allow_headers=["Authorization", "Content-Type", "Idempotency-Key"])

@app.get("/healthz", tags=["operations"])
def healthz():
    return {"status": "ok", "service": "ai-cover-studio-api"}

@app.get("/api/v1/status", tags=["operations"])
def status():
    return {"api": "ready", "environment": settings.environment, "features": {
        "android_foundation": "available", "music_generation": "not_configured",
        "cover_generation": "not_configured", "instrumental_generation": "not_configured",
        "voice_training_or_conversion": "not_configured", "audio_enhancement": "not_configured",
        "cloud_storage": "not_configured", "authentication": "not_configured",
        "credits_and_billing": "not_configured"}}
