create table if not exists public.profiles (
  id uuid primary key references auth.users(id) on delete cascade,
  display_name text,
  role text not null default 'user' check (role in ('user','admin')),
  created_at timestamptz not null default now()
);
create table if not exists public.projects (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null references auth.users(id) on delete cascade,
  title text not null check (char_length(title) between 1 and 120),
  production_type text not null check (production_type in ('song','cover','instrumental','enhancement')),
  status text not null default 'draft' check (status in ('draft','queued','processing','completed','failed','cancelled')),
  created_at timestamptz not null default now(), updated_at timestamptz not null default now()
);
create table if not exists public.music_styles (
  id text primary key, name_ar text not null, category text not null,
  active boolean not null default true, created_at timestamptz not null default now()
);
alter table public.profiles enable row level security;
alter table public.projects enable row level security;
alter table public.music_styles enable row level security;
create policy "profile owner read" on public.profiles for select using (auth.uid() = id);
create policy "profile owner update" on public.profiles for update using (auth.uid() = id) with check (auth.uid() = id);
create policy "project owner access" on public.projects for all using (auth.uid() = user_id) with check (auth.uid() = user_id);
create policy "active styles readable" on public.music_styles for select using (active = true);
