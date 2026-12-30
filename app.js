"use strict";

const STORAGE_KEY = "puzzleverse_state_v1";

const DIFFICULTY_META = {
  EASY: { label: "Easy", basePoints: 10, hintPoints: 5, cls: "easy" },
  MEDIUM: { label: "Medium", basePoints: 20, hintPoints: 10, cls: "medium" },
  HARD: { label: "Hard", basePoints: 30, hintPoints: 15, cls: "hard" }
};

const CATEGORY_LABELS = {
  RIDDLE: "Riddle",
  MATH: "Math",
  WORD: "Word",
  LOGIC: "Logic"
};

// Mirrors src/data/PuzzleBank.java (ArrayList<Puzzle>)
const PUZZLES = [
  // Riddle
  {
    id: "R1",
    category: "RIDDLE",
    difficulty: "EASY",
    question: "I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?",
    answer: "Echo",
    aliases: ["an echo"],
    hint: "You often hear me repeat your voice inside a cave or valley."
  },
  {
    id: "R2",
    category: "RIDDLE",
    difficulty: "EASY",
    question: "I have cities, but no houses. I have mountains, but no trees. I have water, but no fish. What am I?",
    answer: "Map",
    aliases: ["a map"],
    hint: "Travelers use me to find directions and locations."
  },
  {
    id: "R3",
    category: "RIDDLE",
    difficulty: "MEDIUM",
    question: "The more you take, the more you leave behind. What am I?",
    answer: "Footsteps",
    aliases: ["footstep", "steps"],
    hint: "You make these every time you walk on sand or mud."
  },
  {
    id: "R4",
    category: "RIDDLE",
    difficulty: "HARD",
    question: "I have keys that open no locks, space but no room, and you can enter but cannot go outside. What am I?",
    answer: "Keyboard",
    aliases: ["a keyboard"],
    hint: "You are probably typing on me right now."
  },
  // Math
  {
    id: "M1",
    category: "MATH",
    difficulty: "EASY",
    question: "What is the next number in the series: 2, 6, 12, 20, 30, ___?",
    answer: "42",
    aliases: [],
    hint: "Look at the differences between consecutive numbers: +4, +6, +8, +10..."
  },
  {
    id: "M2",
    category: "MATH",
    difficulty: "EASY",
    question: "If 5 notebooks cost 100 rupees, how much do 8 notebooks cost (in rupees)?",
    answer: "160",
    aliases: ["160 rupees", "rs 160"],
    hint: "First find the price of 1 notebook, then multiply by 8."
  },
  {
    id: "M3",
    category: "MATH",
    difficulty: "MEDIUM",
    question: "A number multiplied by 3 and then increased by 7 equals 40. What is the number?",
    answer: "11",
    aliases: [],
    hint: "Subtract 7 from 40 first, then divide the result by 3."
  },
  {
    id: "M4",
    category: "MATH",
    difficulty: "HARD",
    question: "What is the smallest positive integer divisible by 2, 3, 4, 5, and 6?",
    answer: "60",
    aliases: [],
    hint: "Find the Least Common Multiple (LCM) of 4, 5, and 6."
  },
  // Word
  {
    id: "W1",
    category: "WORD",
    difficulty: "EASY",
    question: "Unscramble the letters 'AVJA' to form a popular programming language.",
    answer: "Java",
    aliases: [],
    hint: "This very project is written in it!"
  },
  {
    id: "W2",
    category: "WORD",
    difficulty: "EASY",
    question: "What 5-letter word becomes shorter when you add two letters to it?",
    answer: "Short",
    aliases: [],
    hint: "Read the question literally—add 'e' and 'r' to the word."
  },
  {
    id: "W3",
    category: "WORD",
    difficulty: "MEDIUM",
    question: "Unscramble the letters 'RCETNPYION' to form a key Cyber Security term.",
    answer: "Encryption",
    aliases: [],
    hint: "It converts readable data into secret code to protect it."
  },
  {
    id: "W4",
    category: "WORD",
    difficulty: "HARD",
    question: "What is the term for a word, phrase, or number (like 'madam' or '121') that reads the same forwards and backwards?",
    answer: "Palindrome",
    aliases: ["a palindrome"],
    hint: "It starts with 'P' and ends with 'e' (10 letters)."
  },
  // Logic
  {
    id: "L1",
    category: "LOGIC",
    difficulty: "EASY",
    question: "You pass the person in 2nd place during a race. What place are you in now? (Answer like '1st', '2nd', or '3rd')",
    answer: "2nd",
    aliases: ["second", "2", "2nd place", "second place"],
    hint: "You took the spot of the person you overtook—not the leader's spot."
  },
  {
    id: "L2",
    category: "LOGIC",
    difficulty: "EASY",
    question: "A farmer has 17 sheep. All but 9 run away. How many sheep are left?",
    answer: "9",
    aliases: ["nine", "9 sheep"],
    hint: "Pay close attention to the phrase 'all but 9'."
  },
  {
    id: "L3",
    category: "LOGIC",
    difficulty: "MEDIUM",
    question: "Which letter completes the sequence: O, T, T, F, F, S, S, E, ___?",
    answer: "N",
    aliases: [],
    hint: "Each letter is the first letter of counting numbers: One, Two, Three..."
  },
  {
    id: "L4",
    category: "LOGIC",
    difficulty: "HARD",
    question: "Three switches outside a closed room control three light bulbs inside. You may enter the room only once. What sense besides sight helps you identify which switch controls a bulb that is currently OFF?",
    answer: "Touch",
    aliases: ["heat", "temperature", "feel", "feeling", "warmth"],
    hint: "Turn one switch on for a few minutes, then turn it off before entering."
  }
];

// State mirrors LinkedHashMap<String, Player> (preserving registration order)
let state = {
  players: [], // [{ key, name, country, totalScore, solvedIds: [], hintedIds: [] }]
  activeKey: null
};

let currentCategory = "ALL";
let openPuzzleId = null;
let toastTimer = null;

// --- Helpers ---
function escapeHtml(str) {
  return String(str)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

function normalizeAnswer(text) {
  return String(text || "")
    .trim()
    .toLowerCase()
    .replace(/[.!?]+$/, "")
    .replace(/\s+/g, " ");
}

function formatCountry(raw) {
  return String(raw || "")
    .trim()
    .split(/\s+/)
    .filter(Boolean)
    .map((word) => {
      if (word === word.toUpperCase() && word.length <= 3) {
        return word;
      }
      return word.charAt(0).toUpperCase() + word.slice(1).toLowerCase();
    })
    .join(" ");
}

function saveState() {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
  } catch (_) {
    // Ignore storage errors in restricted browsing modes.
  }
}

function loadState() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (!raw) return;
    const parsed = JSON.parse(raw);
    if (parsed && Array.isArray(parsed.players)) {
      state = {
        players: parsed.players,
        activeKey: parsed.activeKey || null
      };
    }
  } catch (_) {
    state = { players: [], activeKey: null };
  }
}

function getActivePlayer() {
  if (!state.activeKey) return null;
  return state.players.find((p) => p.key === state.activeKey) || null;
}

function showToast(message, type = "info") {
  const toast = document.getElementById("toast");
  toast.textContent = message;
  toast.className = "toast" + (type === "success" ? " success" : type === "error" ? " error" : "");
  if (toastTimer) clearTimeout(toastTimer);
  toastTimer = setTimeout(() => {
    toast.classList.add("hidden");
  }, 4200);
}

// --- Core Game Service Logic (Mirrors PuzzleGameService.java) ---
function registerPlayer(name, country) {
  const cleanName = name.trim();
  const cleanCountry = formatCountry(country);
  if (!cleanName || !cleanCountry) {
    showToast("Player name and country cannot be empty.", "error");
    return false;
  }

  const key = cleanName.toLowerCase();
  if (state.players.some((p) => p.key === key)) {
    showToast(`Player '${cleanName}' is already registered. Use Switch instead.`, "error");
    return false;
  }

  state.players.push({
    key,
    name: cleanName,
    country: cleanCountry,
    totalScore: 0,
    solvedIds: [],
    hintedIds: []
  });
  state.activeKey = key;
  saveState();
  renderAll();
  showToast(`Welcome, ${cleanName} from ${cleanCountry}! You are now the active player.`, "success");
  return true;
}

function switchPlayer(key) {
  const found = state.players.find((p) => p.key === key);
  if (!found) return;
  state.activeKey = found.key;
  saveState();
  renderAll();
  showToast(`Switched active player to ${found.name} (${found.country}).`, "info");
}

function getGlobalLeaderboard() {
  return [...state.players].sort((a, b) => {
    if (b.totalScore !== a.totalScore) return b.totalScore - a.totalScore;
    if (b.solvedIds.length !== a.solvedIds.length) return b.solvedIds.length - a.solvedIds.length;
    return a.name.toLowerCase().localeCompare(b.name.toLowerCase());
  });
}

function getCountryScoresSorted() {
  // Mirrors TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER)
  const map = new Map();
  for (const player of state.players) {
    const key = player.country.toLowerCase();
    if (!map.has(key)) {
      map.set(key, { country: player.country, players: 0, totalScore: 0 });
    }
    const entry = map.get(key);
    entry.players += 1;
    entry.totalScore += player.totalScore;
  }
  return Array.from(map.values()).sort((a, b) =>
    a.country.toLowerCase().localeCompare(b.country.toLowerCase())
  );
}

function checkPuzzleAnswer(puzzle, userInput) {
  const normalized = normalizeAnswer(userInput);
  if (!normalized) return false;
  const accepted = [puzzle.answer, ...(puzzle.aliases || [])].map(normalizeAnswer);
  return accepted.includes(normalized);
}

function loadSamplePlayers() {
  const samples = [
    { name: "Swathi", country: "India", solved: ["R1", "W3"], hinted: ["R3"], totalScore: 40, solvedAll: ["R1", "R3", "W3"] },
    { name: "Emma", country: "USA", solved: ["L3"], hinted: [], totalScore: 20, solvedAll: ["L3"] },
    { name: "Arjun", country: "India", solved: ["M1"], hinted: [], totalScore: 10, solvedAll: ["M1"] }
  ];

  let added = 0;
  for (const s of samples) {
    const key = s.name.toLowerCase();
    if (!state.players.some((p) => p.key === key)) {
      state.players.push({
        key,
        name: s.name,
        country: s.country,
        totalScore: s.totalScore,
        solvedIds: [...s.solvedAll],
        hintedIds: [...s.hinted]
      });
      added++;
    }
  }
  if (!state.activeKey && state.players.length > 0) {
    state.activeKey = state.players[0].key;
  }
  saveState();
  renderAll();
  if (added > 0) {
    showToast(`Loaded ${added} sample player(s). Check Leaderboard and Country-Wise Scores!`, "success");
  } else {
    showToast("Sample players are already loaded.", "info");
  }
}

// --- Rendering ---
function switchTab(tabName) {
  document.querySelectorAll(".tab").forEach((btn) => {
    btn.classList.toggle("active", btn.dataset.tab === tabName);
  });
  document.querySelectorAll(".tab-panel").forEach((panel) => {
    panel.classList.toggle("active", panel.id === `panel-${tabName}`);
  });
}

function renderHeaderAndStats() {
  const active = getActivePlayer();
  const countries = getCountryScoresSorted();

  const dot = document.getElementById("playerDot");
  const chipName = document.getElementById("chipName");
  const chipMeta = document.getElementById("chipMeta");
  const noPlayerBanner = document.getElementById("noPlayerBanner");

  if (active) {
    dot.classList.remove("offline");
    chipName.textContent = `${active.name} (${active.country})`;
    chipMeta.textContent = `${active.totalScore} pts \u2022 ${active.solvedIds.length}/${PUZZLES.length} solved`;
    noPlayerBanner.classList.add("hidden");
    document.getElementById("statScore").textContent = `${active.totalScore} pts`;
    document.getElementById("statSolved").textContent = `${active.solvedIds.length} / ${PUZZLES.length} puzzles solved`;
  } else {
    dot.classList.add("offline");
    chipName.textContent = "No Active Player";
    chipMeta.textContent = "Register to start scoring";
    noPlayerBanner.classList.remove("hidden");
    document.getElementById("statScore").textContent = "0 pts";
    document.getElementById("statSolved").textContent = `0 / ${PUZZLES.length} puzzles solved`;
  }

  document.getElementById("statPlayers").textContent = String(state.players.length);
  document.getElementById("statCountries").textContent = String(countries.length);
}

function renderPuzzles() {
  const active = getActivePlayer();
  const grid = document.getElementById("puzzleGrid");
  const filtered = currentCategory === "ALL"
    ? PUZZLES
    : PUZZLES.filter((p) => p.category === currentCategory);

  grid.innerHTML = filtered.map((p) => {
    const diff = DIFFICULTY_META[p.difficulty];
    const isSolved = active ? active.solvedIds.includes(p.id) : false;
    const isHinted = active ? active.hintedIds.includes(p.id) : false;

    let cardCls = "puzzle-card";
    let statusCls = "unsolved";
    let statusText = `${diff.basePoints} pts`;

    if (isSolved) {
      cardCls += " solved";
      statusCls = "solved";
      statusText = "Solved";
    } else if (isHinted) {
      cardCls += " hinted";
      statusCls = "hinted";
      statusText = `Hint used \u2022 ${diff.hintPoints} pts`;
    }

    return `
      <article class="${cardCls}" data-puzzle-id="${p.id}" tabindex="0" role="button" aria-label="Open puzzle ${p.id}">
        <div class="badge-row">
          <span class="badge badge-id">${escapeHtml(p.id)}</span>
          <span class="badge badge-cat">${escapeHtml(CATEGORY_LABELS[p.category])}</span>
          <span class="badge badge-diff ${diff.cls}">${escapeHtml(diff.label)}</span>
        </div>
        <p class="puzzle-preview">${escapeHtml(p.question)}</p>
        <div class="puzzle-foot">
          <span class="status-tag ${statusCls}">${escapeHtml(statusText)}</span>
          <span>${isSolved ? "Review" : "Solve \u2192"}</span>
        </div>
      </article>
    `;
  }).join("");

  grid.querySelectorAll(".puzzle-card").forEach((card) => {
    const open = () => openPuzzleModal(card.dataset.puzzleId);
    card.addEventListener("click", open);
    card.addEventListener("keydown", (e) => {
      if (e.key === "Enter" || e.key === " ") {
        e.preventDefault();
        open();
      }
    });
  });
}

function renderPlayersTable() {
  const tbody = document.getElementById("playersTableBody");
  if (state.players.length === 0) {
    tbody.innerHTML = `<tr><td colspan="6" class="empty-cell">No players registered yet. Add one on the left or load sample players.</td></tr>`;
    return;
  }

  tbody.innerHTML = state.players.map((p, idx) => {
    const isActive = p.key === state.activeKey;
    return `
      <tr class="${isActive ? "active-row" : ""}">
        <td>${idx + 1}</td>
        <td><strong>${escapeHtml(p.name)}</strong>${isActive ? ' <small style="color:var(--primary)">(Active)</small>' : ""}</td>
        <td>${escapeHtml(p.country)}</td>
        <td>${p.solvedIds.length}/${PUZZLES.length}</td>
        <td><strong>${p.totalScore}</strong></td>
        <td>
          ${isActive
            ? '<span class="muted" style="font-size:0.82rem;">Selected</span>'
            : `<button class="btn btn-secondary btn-sm btn-switch" data-key="${escapeHtml(p.key)}" type="button">Switch</button>`
          }
        </td>
      </tr>
    `;
  }).join("");

  tbody.querySelectorAll(".btn-switch").forEach((btn) => {
    btn.addEventListener("click", () => switchPlayer(btn.dataset.key));
  });
}

function renderLeaderboard() {
  const lbBody = document.getElementById("leaderboardTableBody");
  const sorted = getGlobalLeaderboard();

  if (sorted.length === 0) {
    lbBody.innerHTML = `<tr><td colspan="5" class="empty-cell">No scores yet. Register a player and solve a puzzle!</td></tr>`;
  } else {
    lbBody.innerHTML = sorted.map((p, i) => {
      const rank = i + 1;
      const rankCls = rank <= 3 ? ` r${rank}` : "";
      return `
        <tr class="${p.key === state.activeKey ? "active-row" : ""}">
          <td><span class="rank-pill${rankCls}">${rank}</span></td>
          <td><strong>${escapeHtml(p.name)}</strong></td>
          <td>${escapeHtml(p.country)}</td>
          <td>${p.solvedIds.length}</td>
          <td><strong>${p.totalScore} pts</strong></td>
        </tr>
      `;
    }).join("");
  }

  const countryBars = document.getElementById("countryBars");
  const countries = getCountryScoresSorted();
  if (countries.length === 0) {
    countryBars.innerHTML = `<p class="empty-cell">No country data available yet.</p>`;
    return;
  }

  const maxScore = Math.max(1, ...countries.map((c) => c.totalScore));
  countryBars.innerHTML = countries.map((c) => {
    const pct = Math.max(c.totalScore > 0 ? 6 : 0, Math.round((c.totalScore / maxScore) * 100));
    return `
      <div class="country-row">
        <div class="country-meta">
          <span><strong>${escapeHtml(c.country)}</strong> <span class="muted">(${c.players} player${c.players === 1 ? "" : "s"})</span></span>
          <strong>${c.totalScore} pts</strong>
        </div>
        <div class="country-track">
          <div class="country-fill" style="width:${pct}%"></div>
        </div>
      </div>
    `;
  }).join("");
}

function renderInspector() {
  const active = getActivePlayer();
  const countries = getCountryScoresSorted();
  const countryMapPreview = countries.map((c) => `${c.country}=${c.totalScore}`).join(", ") || "empty";
  const playerOrderPreview = state.players.map((p) => p.name).join(" -> ") || "empty";
  const solvedPreview = active && active.solvedIds.length > 0 ? active.solvedIds.join(", ") : "empty";
  const hintedPreview = active && active.hintedIds.length > 0 ? active.hintedIds.join(", ") : "empty";

  document.getElementById("collectionsInspector").innerHTML = `
    <div class="inspector-item">
      <header><span>ArrayList&lt;Puzzle&gt;</span><span>${PUZZLES.length} items</span></header>
      <p>[${PUZZLES.map((p) => p.id).join(", ")}]</p>
    </div>
    <div class="inspector-item">
      <header><span>LinkedHashMap&lt;String, Player&gt;</span><span>${state.players.length} entries</span></header>
      <p>Order: ${escapeHtml(playerOrderPreview)}</p>
    </div>
    <div class="inspector-item">
      <header><span>HashSet&lt;String&gt; (Active Player)</span><span>${active ? active.solvedIds.length : 0} solved</span></header>
      <p>solvedPuzzleIds: {${escapeHtml(solvedPreview)}}<br/>hintedPuzzleIds: {${escapeHtml(hintedPreview)}}</p>
    </div>
    <div class="inspector-item">
      <header><span>TreeMap&lt;String, Integer&gt;</span><span>${countries.length} countries</span></header>
      <p>Sorted A-Z: {${escapeHtml(countryMapPreview)}}</p>
    </div>
  `;
}

function renderAll() {
  renderHeaderAndStats();
  renderPuzzles();
  renderPlayersTable();
  renderLeaderboard();
  renderInspector();
}

// --- Modal Logic ---
function openPuzzleModal(puzzleId) {
  const active = getActivePlayer();
  if (!active) {
    showToast("Please register a player first before solving puzzles.", "error");
    switchTab("players");
    document.getElementById("inputName").focus();
    return;
  }

  const puzzle = PUZZLES.find((p) => p.id === puzzleId);
  if (!puzzle) return;
  openPuzzleId = puzzleId;

  const diff = DIFFICULTY_META[puzzle.difficulty];
  const isSolved = active.solvedIds.includes(puzzle.id);
  const isHinted = active.hintedIds.includes(puzzle.id);

  document.getElementById("modalId").textContent = puzzle.id;
  document.getElementById("modalCategory").textContent = CATEGORY_LABELS[puzzle.category];
  const diffEl = document.getElementById("modalDifficulty");
  diffEl.textContent = diff.label;
  diffEl.className = `badge badge-diff ${diff.cls}`;
  document.getElementById("modalTitle").textContent = `${CATEGORY_LABELS[puzzle.category]} Challenge`;
  document.getElementById("modalQuestion").textContent = puzzle.question;

  const pointsText = document.getElementById("modalPointsText");
  const hintRule = document.getElementById("modalHintRule");
  const hintBox = document.getElementById("modalHintBox");
  const feedback = document.getElementById("modalFeedback");
  const answerInput = document.getElementById("inputAnswer");
  const btnHint = document.getElementById("btnUseHint");
  const btnSubmit = document.getElementById("btnSubmitAnswer");

  feedback.className = "feedback-box hidden";
  answerInput.value = "";

  if (isSolved) {
    pointsText.textContent = "Already Solved";
    hintRule.textContent = "Repeated scoring prevented (0 pts)";
    hintBox.classList.add("hidden");
    feedback.className = "feedback-box info";
    feedback.textContent = `Answer: ${puzzle.answer}. You already solved this puzzle — repeated puzzle scoring is prevented (0 points awarded).`;
    answerInput.disabled = true;
    btnHint.disabled = true;
    btnSubmit.disabled = true;
  } else {
    answerInput.disabled = false;
    btnHint.disabled = false;
    btnSubmit.disabled = false;
    if (isHinted) {
      pointsText.textContent = `Worth ${diff.hintPoints} pts (Hint used)`;
      hintRule.textContent = `Reduced from ${diff.basePoints} pts (50% rule)`;
      hintBox.textContent = `Hint: ${puzzle.hint}`;
      hintBox.classList.remove("hidden");
      btnHint.textContent = "Hint Revealed";
      btnHint.disabled = true;
    } else {
      pointsText.textContent = `Worth ${diff.basePoints} pts`;
      hintRule.textContent = `Hint reduces score by 50% (to ${diff.hintPoints} pts)`;
      hintBox.classList.add("hidden");
      btnHint.textContent = `Use Hint (${diff.hintPoints} pts)`;
    }
  }

  document.getElementById("puzzleModal").classList.remove("hidden");
  if (!isSolved) {
    setTimeout(() => answerInput.focus(), 50);
  }
}

function closePuzzleModal() {
  openPuzzleId = null;
  document.getElementById("puzzleModal").classList.add("hidden");
}

// --- Event Wiring ---
function init() {
  loadState();
  renderAll();

  document.querySelectorAll(".tab").forEach((btn) => {
    btn.addEventListener("click", () => switchTab(btn.dataset.tab));
  });

  document.getElementById("btnQuickSwitch").addEventListener("click", () => switchTab("players"));
  document.getElementById("btnGoRegister").addEventListener("click", () => {
    switchTab("players");
    document.getElementById("inputName").focus();
  });

  document.querySelectorAll(".pill").forEach((pill) => {
    pill.addEventListener("click", () => {
      document.querySelectorAll(".pill").forEach((p) => p.classList.remove("active"));
      pill.classList.add("active");
      currentCategory = pill.dataset.category;
      renderPuzzles();
    });
  });

  document.getElementById("registerForm").addEventListener("submit", (e) => {
    e.preventDefault();
    const nameEl = document.getElementById("inputName");
    const countryEl = document.getElementById("inputCountry");
    if (registerPlayer(nameEl.value, countryEl.value)) {
      nameEl.value = "";
      countryEl.value = "";
    }
  });

  document.getElementById("btnLoadSamples").addEventListener("click", loadSamplePlayers);

  document.getElementById("btnResetData").addEventListener("click", () => {
    if (state.players.length === 0) return;
    if (window.confirm("Reset all registered players and scores? This cannot be undone.")) {
      state = { players: [], activeKey: null };
      saveState();
      renderAll();
      showToast("All player data has been reset.", "info");
    }
  });

  document.getElementById("btnCloseModal").addEventListener("click", closePuzzleModal);
  document.getElementById("puzzleModal").addEventListener("click", (e) => {
    if (e.target.id === "puzzleModal") closePuzzleModal();
  });
  document.addEventListener("keydown", (e) => {
    if (e.key === "Escape" && openPuzzleId) closePuzzleModal();
  });

  document.getElementById("btnUseHint").addEventListener("click", () => {
    const active = getActivePlayer();
    const puzzle = PUZZLES.find((p) => p.id === openPuzzleId);
    if (!active || !puzzle || active.solvedIds.includes(puzzle.id)) return;

    const diff = DIFFICULTY_META[puzzle.difficulty];
    if (!active.hintedIds.includes(puzzle.id)) {
      active.hintedIds.push(puzzle.id);
      saveState();
      renderAll();
    }

    document.getElementById("modalHintBox").textContent = `Hint: ${puzzle.hint}`;
    document.getElementById("modalHintBox").classList.remove("hidden");
    document.getElementById("modalPointsText").textContent = `Worth ${diff.hintPoints} pts (Hint used)`;
    document.getElementById("modalHintRule").textContent = `Reduced from ${diff.basePoints} pts (50% rule)`;
    const btnHint = document.getElementById("btnUseHint");
    btnHint.textContent = "Hint Revealed";
    btnHint.disabled = true;
    document.getElementById("inputAnswer").focus();
  });

  document.getElementById("answerForm").addEventListener("submit", (e) => {
    e.preventDefault();
    const active = getActivePlayer();
    const puzzle = PUZZLES.find((p) => p.id === openPuzzleId);
    if (!active || !puzzle) return;

    const feedback = document.getElementById("modalFeedback");
    const answerEl = document.getElementById("inputAnswer");
    const rawAnswer = answerEl.value.trim();

    if (!rawAnswer) {
      feedback.className = "feedback-box wrong";
      feedback.textContent = "Please enter an answer first.";
      return;
    }

    if (active.solvedIds.includes(puzzle.id)) {
      feedback.className = "feedback-box info";
      feedback.textContent = "Already solved — repeated scoring is prevented (0 points awarded).";
      return;
    }

    if (checkPuzzleAnswer(puzzle, rawAnswer)) {
      const diff = DIFFICULTY_META[puzzle.difficulty];
      const usedHint = active.hintedIds.includes(puzzle.id);
      const earned = usedHint ? diff.hintPoints : diff.basePoints;
      active.solvedIds.push(puzzle.id);
      active.totalScore += earned;
      saveState();
      renderAll();

      feedback.className = "feedback-box success";
      feedback.textContent = usedHint
        ? `Correct! You earned ${earned} pts (50% hint reduction applied). Total score: ${active.totalScore} pts.`
        : `Correct! You earned ${earned} pts (Full score!). Total score: ${active.totalScore} pts.`;

      document.getElementById("modalPointsText").textContent = "Solved!";
      document.getElementById("modalHintRule").textContent = `Earned ${earned} pts`;
      answerEl.disabled = true;
      document.getElementById("btnUseHint").disabled = true;
      document.getElementById("btnSubmitAnswer").disabled = true;
      showToast(`${active.name} solved ${puzzle.id} and earned +${earned} pts!`, "success");
    } else {
      feedback.className = "feedback-box wrong";
      feedback.textContent = "Not quite right! Try again or use a hint (reduces points by 50%).";
      answerEl.select();
    }
  });
}

document.addEventListener("DOMContentLoaded", init);
