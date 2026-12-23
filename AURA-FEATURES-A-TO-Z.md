# AURA — Feature List A to Z

Android phone ke liye personal AI assistant. Free-first, Hindi/Hinglish voice, Moto G35 par chale.
Research: Google Gemini/Assistant, Alexa, Siri, Bixby, aur open-source Jarvis projects
(judejulius/jarvis, AnaaySampat/jarvis, naveen-anon/JarvisAI, Model-jarvis, OpenDroid, Vaani)
dekh ke banayi gayi list hai. Jo unme hai, wo sab yahan hai — plus tumhare purane
JARVIS/MYRA/AURA plan wale features.

## Sach pehle samajh lo
Sab feature ek APK me ek din me nahi aata. Isliye har feature par Phase likha hai:
- **Phase 1 (pehla version):** jo pehle APK me sach me chalega
- **Phase 2 (dusra):** uske baad add hoga
- **Phase 3 (teesra):** sabse mushkil, sabse baad me

Mushkil level: Aasan / Medium / Hard.
Fake button nahi hoga — jo feature list me Phase 1 hai, wo chalega, baaki baad me aayega.

---

## 1. Voice — Sunna aur Bolna
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Hey AURA wake word | Naam bolte hi jaag jaye, bina app khole | openWakeWord / sherpa-onnx KWS, foreground service, RECORD_AUDIO | Hard | 2 |
| Tap karke bolo | Mic button dabao, bolo | Android SpeechRecognizer hi-IN/en-IN | Aasan | 1 |
| Floating orb | Har app ke upar chhota gola, wahi se bolo | SYSTEM_ALERT_WINDOW overlay | Medium | 2 |
| Hindi/Hinglish samajh | "papa ko call karo", "gaana chalao" samjhe | Intent parser + Hinglish rules + LLM | Medium | 1 |
| Bolke jawab | Cute natural awaaz me jawab de | Android TTS Hindi voice, baad me Piper offline voice | Aasan | 1 |
| Beech me toko | Bolte hue roko, nayi baat bolo (barge-in) | Echo cancellation + VAD | Hard | 3 |
| Lagatar baat-cheet | Jawab ke baad mic khud khule, conversation mode | STT/TTS loop | Medium | 2 |
| Dheere bolo mode | Fussfusahat bhi sune | Zyada silence time + gain boost | Medium | 2 |
| Ek saans me kai kaam | "Torch on karo aur alarm lagao" ek saath | Compound intent parser | Medium | 2 |
| Tumhari boli seekhe | Jaise tum bolte ho waise samjhe, yaad rakhe | Learned phrasings memory | Medium | 2 |
| Lock screen se bolo | Phone band ho tab bhi kuch kaam | Foreground service + notification action | Hard | 3 |
| Widget / shortcut | Home screen widget, power button shortcut | AppWidget + assist role | Medium | 2 |

## 2. Dimaag — AI Brain
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Rule-based dimaag | Bina internet, bina key, turant command samjhe | Kotlin intent engine | Aasan | 1 |
| Online AI (free) | Mushkil sawal, kahani, script, padhai | Gemini/Groq free tier key user ki apni | Medium | 2 |
| Offline AI model | Bina internet baat-cheet | llama.cpp + GGUF chhota model (1B-1.7B) | Hard | 3 |
| Model badlo | Speed wala ya dimaag wala model chuno | In-app model downloader | Hard | 3 |
| Soch ke plan banaye | Bada kaam chhote steps me tode, ek-ek karke kare | Agent loop plan-execute-verify | Hard | 3 |
| Galti sudhaare | Kaam fail ho to dusra tareeka try kare | Verify + retry logic | Hard | 3 |
| Web search jawab | Taaza jaankari, source ke saath | DuckDuckGo/Wikipedia free, bina key | Medium | 2 |
| Mausam | Aaj ka mausam bole | Open-Meteo free API, bina key | Aasan | 1 |
| Khabar | Subah ki headlines | Google News RSS free | Aasan | 2 |
| Hisaab / conversion | Calculator, unit badlo, currency | Local code + free rate API | Aasan | 1 |
| Anuvaad | Hindi-English turant translate | ML Kit on-device translate free | Medium | 2 |
| Kahani / script / caption | Reel script, caption, hashtags likhe | Online AI | Medium | 2 |
| Padhai mode | Sawal samjhaye, quiz le, notes banaye | Online AI + memory | Medium | 2 |
| Code madad | Code likhe, galti bataye | Online AI | Medium | 3 |

## 3. Memory — Yaad
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Baatein yaad rakhe | "Mera naam yaad rakho" type facts | Room/SQLite local | Aasan | 1 |
| Pasand yaad | Khana, gaana, kaam ki pasand | Memory categories | Aasan | 1 |
| Purani chat | Pichli baat-cheet dhundhe | Chat history search | Aasan | 1 |
| Logon ki jaankari | Kaun kya hai, rishta yaad | Contact aliases | Medium | 2 |
| Project memory | Har project ki halat yaad | Project notes | Medium | 2 |
| Aadat pehchane | Roz ka pattern dekh ke routine suggest kare | Usage stats analysis | Hard | 3 |
| Memory dekho/badlo | Kya yaad hai dikhe, delete ho sake | Memory screen | Aasan | 1 |
| Backup | Memory ka backup file, dusre phone me le jao | Export/import encrypted | Medium | 2 |
| Secret guard | Password/OTP yaad karne se mana kare | Sensitive filter | Aasan | 1 |

## 4. Phone Control — Settings aur Device
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| App kholo | Koi bhi app naam se khule | PackageManager intent | Aasan | 1 |
| Torch | On/off bolo | CameraManager | Aasan | 1 |
| Volume / brightness | Badhao-ghatao | AudioManager, WRITE_SETTINGS | Aasan | 1 |
| Alarm / timer / reminder | Bolke lagao | AlarmClock intent + WorkManager | Aasan | 1 |
| Wi-Fi / Bluetooth page | Settings khole (Android seedha toggle nahi deta) | Settings panel intent | Aasan | 1 |
| DND / silent mode | Chup mode on/off | NotificationManager policy | Medium | 2 |
| Screenshot lo | Screen ki photo | Accessibility screenshot API | Medium | 2 |
| Battery / storage batao | Kitni bachi hai bole | BatteryManager, StatFs | Aasan | 1 |
| Clipboard | Copy-paste madad | ClipboardManager | Aasan | 2 |
| Phone dhundho / ring | Zor se bajaye | MediaPlayer max volume | Aasan | 2 |
| Restart / lock | Screen band kare | Accessibility global action | Medium | 2 |

## 5. Screen Control — Phone Chalana
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Screen padhe | Screen par kya hai bole | AccessibilityService | Hard | 2 |
| Tap / scroll / type | Tumhare bolne par button dabaye | Accessibility gestures | Hard | 2 |
| Back / Home / Recents | Navigation bolo | Global actions | Medium | 2 |
| Form bharo | Naam-number type kare | Accessibility set text | Hard | 3 |
| App ke andar kaam | Chat dhundhe, message likhe, tum Send dabao | Accessibility + AI plan | Hard | 3 |
| STOP button | Galat kare to turant roko, har screen par | Floating overlay | Medium | 2 |
| Cursor dikhe | Kahan tap kar raha hai dikhe | Overlay cursor | Medium | 3 |
| Sikhao mode | "Dark mode kaise on karu" step-by-step dikhaye | Accessibility + guide | Hard | 3 |

## 6. Call aur Message
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Call karo | Naam bolke call, pehle confirm | CALL_PHONE + contacts | Aasan | 1 |
| SMS bhejo | Bolke message, confirm ke baad | SEND_SMS | Medium | 2 |
| WhatsApp draft | Message likh ke taiyaar, tum bhejo | WhatsApp intent | Aasan | 1 |
| WhatsApp auto bhejo | Khud bhej de (confirm ke saath) | Accessibility / notification reply | Hard | 3 |
| Notification padhe | Kaun sa message aaya bole | NotificationListenerService | Medium | 2 |
| Notification jawab | Bolke reply kare | RemoteInput | Hard | 3 |
| Missed call batao | Kaunsi call chhooti | Call log permission | Medium | 2 |
| Voice note samjhe | WhatsApp voice note ka matlab bole | STT transcription | Hard | 3 |
| Spam roke | Faltu call/message pehchane | Number pattern + list | Medium | 3 |
| Email padhe/likhe | Mail summary, draft | Gmail API (user login) | Hard | 3 |

## 7. Camera aur Vision — Dekhna
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Photo lo bolo | Camera khule, photo le | Camera intent | Aasan | 1 |
| Photo me kya hai | Tasveer samjhaye | Online vision AI / ML Kit labels | Medium | 2 |
| Text padhe (OCR) | Photo ka likha padhe | ML Kit text recognition free | Medium | 2 |
| QR / barcode scan | Scan karke batao | ML Kit barcode | Aasan | 2 |
| Cheez pehchane | Saamne kya hai bole | Camera + vision | Hard | 3 |
| Document scan | Kagaz saaf scan PDF banaye | ML Kit document scanner | Medium | 3 |
| Screen samjhe | Screen dekh ke sawal ka jawab | Screenshot + vision AI | Hard | 3 |

## 8. Kaam — Productivity
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Note banao | Bolke note save | Room database | Aasan | 1 |
| List banao | Shopping list, kaam ki list | Room + voice add | Aasan | 1 |
| Calendar event | Bolke event lagao | Calendar provider | Medium | 2 |
| Subah briefing | Mausam + khabar + aaj ke kaam ek saath bole | Weather + RSS + reminders | Medium | 2 |
| File dhundho | Photo/document naam se dhundhe | MediaStore search | Medium | 2 |
| PDF padhe | PDF ka summary bole | PDF parser + AI | Medium | 3 |
| Lamba text chhota kare | Article/message summary | Online AI | Medium | 2 |
| Jawab draft kare | Message ka jawab tumhare style me | Online AI + memory | Medium | 3 |
| Goal tracker | Sapna/target progress yaad rakhe | Local database | Aasan | 2 |

## 9. Entertainment
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Gaana chalao | YouTube/Spotify par search karke chalaye | App intent search | Aasan | 1 |
| Video chalao | Naam bolke video | YouTube intent | Aasan | 1 |
| Joke / kahani sunao | Hasaye, kahani bole | Local jokes + AI | Aasan | 1 |
| Game khelo | Quiz, number game voice se | Local game logic | Aasan | 2 |
| Radio / podcast | Sunaye | Streaming intent | Medium | 3 |

## 10. Ghar aur TV
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| TV remote | Volume, channel, home/back | Wi-Fi TV API (MiLink/Android TV) | Hard | 3 |
| Smart light/plug | On/off bolo | Wi-Fi device API / MQTT | Hard | 3 |
| Ghar routine | "Good night" = sab band, DND on | Routine engine | Medium | 3 |

## 11. Paisa aur Shopping
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Kharcha likho | "50 rupaye chai" note kare, total bole | Local database | Aasan | 2 |
| Udhari yaad | Kisne kitna diya/lena hai | Local database | Aasan | 2 |
| Price compare madad | Web par daam dhundhe | Web search | Medium | 3 |
| Order kabhi khud nahi | Paisa wala kaam hamesha tum confirm karoge | Safety rule | — | 1 |

## 12. Health aur Roz ka Jeevan
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Paani reminder | Time par yaad dilaye | WorkManager | Aasan | 2 |
| Dawai reminder | Time par bole | Alarm + TTS | Aasan | 2 |
| Kadam gine | Steps batao | Step counter sensor | Medium | 3 |
| Neend routine | Sone ka time, subah alarm | Routine | Aasan | 2 |

## 13. Jagah aur Safar
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Rasta batao | Maps me route khole | Maps intent | Aasan | 1 |
| Paas kya hai | Dukaan, station dhundhe | Maps search intent | Aasan | 2 |
| Jagah yaad rakhe | "Yahan cycle khadi hai" save | GPS + memory | Medium | 2 |

## 14. Avatar aur Personality
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Jeeta gola (orb) | Sunte/bolte hue hile, rang badle | Compose/Canvas animation | Aasan | 1 |
| Expressions | Khush, sochti, hairaan chehra | 2D avatar states | Medium | 2 |
| 3D avatar Evelyn | Blink, wave, sar hilaye | Procedural 3D / model | Hard | 3 |
| Lip-sync | Bolne par muh hile | TTS timing + avatar | Hard | 3 |
| Personality | Warm, caring, playful dost jaisi | Prompt + reply style | Aasan | 1 |
| Naam se bulaye | Tumhe tumhare pasandeeda naam se | Memory | Aasan | 1 |
| Mood samjhe | Udaas lago to dilasa de | Voice tone + words | Hard | 3 |

## 15. Automation — Routines
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Good morning routine | Ek bolo, mausam+khabar+kaam bole | Routine engine | Medium | 2 |
| Good night routine | DND, alarm, kal ka plan | Routine engine | Medium | 2 |
| Time par kaam | Roz 7 baje briefing | WorkManager/AlarmManager | Medium | 2 |
| Apna shortcut banao | "Reel mode" = camera+light+timer | Custom command builder | Medium | 3 |
| App khulte hi kaam | YouTube khule to volume set | Accessibility event | Hard | 3 |

## 16. Security aur Privacy
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| ON / SLEEP / OFF | Teen mode, tumhare control me | Foreground service states | Medium | 1 |
| Confirm wala kaam | Call/message/paisa pehle poochhe | Confirmation dialog/voice | Aasan | 1 |
| Owner awaaz pehchan | Sirf tumhari awaaz par khule | Voice profile matching | Hard | 3 |
| Data phone me hi | Memory/chat bahar nahi jati | Local storage, encrypted | Medium | 1 |
| Kya kiya log | Har action ka record dikhe | Action audit log | Aasan | 2 |
| Undo | Galat kaam wapas lo jahan ho sake | Undo stack | Hard | 3 |
| Mic band button | Ek tap me sunna band | Service toggle | Aasan | 1 |

## 17. Offline — Bina Internet
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Offline command | App, torch, alarm bina net | Rule engine | Aasan | 1 |
| Offline sunna | Bina net Hindi STT | sherpa-onnx / Vosk Hindi model | Hard | 3 |
| Offline bolna | Bina net awaaz | Piper voice / Android TTS | Medium | 2 |
| Offline dimaag | Bina net baat-cheet | GGUF model llama.cpp | Hard | 3 |
| Airplane mode full | Net band, phir bhi assistant | Upar sab mila ke | Hard | 3 |

## 18. Creative Kaam (tumhare kaam ke liye)
| Feature | Kya karega | Kaise banega | Mushkil | Phase |
|---|---|---|---|---|
| Reel idea/script | Bolke script likhwaye | Online AI | Medium | 2 |
| Caption + hashtag | Taiyaar caption de | Online AI | Medium | 2 |
| Photo edit madad | Photo bhejo, edit suggestion | Vision AI | Hard | 3 |
| Voice note se script | Bolo, saaf script ban jaye | STT + AI saaf kare | Medium | 2 |

---

## Phase plan — sach wala
- **Phase 1 pehla APK:** sunna-bolna Hindi, app kholna, torch/volume/alarm/timer, mausam, hisaab,
  note/list, memory, call confirm ke saath, WhatsApp draft, gaana/video, rasta, joke, orb avatar,
  ON/SLEEP/OFF, personality. Ye sab bina paisa, bina API key chalega.
- **Phase 2 dusra:** Hey AURA wake word, floating orb, screen padhna/tap/scroll, notification padhna,
  online free AI, web search, khabar, briefing, routines, expressions, calendar, kharcha, OCR/QR.
- **Phase 3 teesra:** offline AI model, offline Hindi sunna, 3D avatar lip-sync, owner awaaz pehchan,
  TV/ghar control, WhatsApp auto-send confirm ke saath, khud plan bana ke bada kaam.

## Sources (research)
- https://github.com/judejulius/jarvis
- https://github.com/AnaaySampat/jarvis
- https://github.com/naveen-anon/JarvisAI
- https://github.com/codexwith-raj-sudorm/model-jarvis/blob/HEAD/jarvis/docs/local-ai-assistant-idea.md
- https://github.com/JMAN730/opendroid
- https://github.com/TanmayGahlot/Vaani
- https://digitaltatva.com/how-to-use-gemini-live/
- https://www.androidauthority.com/bixby-vs-google-assistant-vs-siri-763201/
