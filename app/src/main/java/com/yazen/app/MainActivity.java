<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>المصممة أم يزن | تطبيق الكروشيه</title>
<link href="https://fonts.googleapis.com/css2?family=Tajawal:wght@400;500;700;800&family=Amiri:wght@700&display=swap" rel="stylesheet">
<style>
:root{--rose:#b76e79;--rose-dark:#8e4a55;--cream:#fbf6f1;--ink:#3b2f33;--gold:#c9a227;--card:#fff;--soft:#f3e6e8}
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Tajawal',sans-serif;background:var(--cream);color:var(--ink);min-height:100vh}
.screen{display:none;min-height:100vh}.screen.active{display:block}
header{position:sticky;top:0;z-index:30;background:rgba(251,246,241,.94);backdrop-filter:blur(10px);border-bottom:1px solid #e8d8d8}
.nav{max-width:1100px;margin:auto;display:flex;align-items:center;justify-content:space-between;gap:16px;padding:14px 20px}
.brand{display:flex;align-items:center;gap:12px}
.logo{width:46px;height:46px;border-radius:16px;background:linear-gradient(135deg,var(--rose),var(--rose-dark));color:#fff;display:grid;place-items:center;font-weight:800;font-size:20px;box-shadow:0 8px 20px rgba(183,110,121,.25)}
.brand h1{font-size:19px;font-weight:800}.brand small{color:#8a7378;font-size:12px;display:block}
nav{display:flex;gap:6px}
.navbtn{border:0;background:transparent;padding:10px 14px;border-radius:999px;font:inherit;font-weight:700;color:#7a6166;cursor:pointer;transition:.2s}
.navbtn:hover{background:var(--soft);color:var(--rose-dark)}.navbtn.active{background:var(--rose);color:#fff}
.userchip{display:flex;align-items:center;gap:8px;background:#fff;border:1px solid #eadad9;padding:8px 12px;border-radius:999px;font-weight:700;font-size:13px}
.avatar{width:28px;height:28px;border-radius:50%;background:var(--rose);color:#fff;display:grid;place-items:center;font-size:12px}
.bell{position:relative;border:0;background:#fff;border:1px solid #eadad9;width:40px;height:40px;border-radius:50%;cursor:pointer;font-size:17px}
.dot{position:absolute;top:7px;left:8px;width:9px;height:9px;background:#d9534f;border-radius:50%;border:2px solid #fff}
main{max-width:1100px;margin:auto;padding:28px 20px 80px}
.hero{position:relative;overflow:hidden;border-radius:28px;background:linear-gradient(120deg,#fff,#f8e8ea 45%,#f3dede);padding:38px;display:grid;grid-template-columns:1.2fr .8fr;gap:24px;box-shadow:0 20px 50px rgba(142,74,85,.10);margin-bottom:28px}
.hero h2{font-family:'Amiri',serif;font-size:40px;line-height:1.25;color:var(--rose-dark)}
.hero p{margin:14px 0 22px;color:#6d5a5f;font-size:17px;max-width:520px}
.btn{display:inline-flex;align-items:center;gap:8px;border:0;cursor:pointer;font:inherit;font-weight:800;padding:13px 22px;border-radius:999px;transition:.2s}
.btn-primary{background:var(--rose);color:#fff;box-shadow:0 10px 24px rgba(183,110,121,.30)}.btn-primary:hover{background:var(--rose-dark);transform:translateY(-2px)}
.btn-ghost{background:transparent;border:1.5px solid var(--rose);color:var(--rose-dark)}.btn-ghost:hover{background:#fff}
.hero-art{display:grid;place-items:center}.hook{width:190px;height:190px;border-radius:50%;background:#fff;display:grid;place-items:center;font-size:80px;box-shadow:inset 0 0 0 10px var(--soft),0 18px 40px rgba(142,74,85,.15)}
.stats{display:grid;grid-template-columns:repeat(4,1fr);gap:14px;margin-bottom:30px}
.stat{background:var(--card);border:1px solid #eddede;border-radius:20px;padding:18px;text-align:center}
.stat b{display:block;font-size:26px;color:var(--rose-dark)}.stat span{font-size:13px;color:#8a7378}
.section-title{display:flex;align-items:end;justify-content:space-between;margin:8px 0 16px}
.section-title h3{font-size:24px;font-weight:800}.section-title a{color:var(--rose-dark);font-weight:700;text-decoration:none;font-size:14px;cursor:pointer}
.grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(250px,1fr));gap:18px}
.card{background:var(--card);border:1px solid #eddede;border-radius:22px;overflow:hidden;box-shadow:0 10px 25px rgba(59,47,51,.06);transition:.25s;cursor:pointer}
.card:hover{transform:translateY(-4px);box-shadow:0 18px 40px rgba(142,74,85,.13)}
.thumb{height:150px;display:grid;place-items:center;font-size:54px;color:#fff;position:relative}
.t1{background:linear-gradient(135deg,#d98b96,#8e4a55)}.t2{background:linear-gradient(135deg,#c9a227,#8a6d16)}.t3{background:linear-gradient(135deg,#8fae9e,#4c6e60)}.t4{background:linear-gradient(135deg,#a58fc0,#5b4a77)}.t5{background:linear-gradient(135deg,#e2a76f,#96552a)}.t6{background:linear-gradient(135deg,#7fa8c9,#33566f)}
.fav{position:absolute;top:12px;left:12px;background:rgba(255,255,255,.9);border:0;width:38px;height:38px;border-radius:50%;font-size:17px;cursor:pointer}
.card-body{padding:16px}.tag{display:inline-block;background:var(--soft);color:var(--rose-dark);font-size:11px;font-weight:800;padding:5px 10px;border-radius:999px;margin-bottom:8px}
.card h4{font-size:17px;margin-bottom:6px}.card p{font-size:13.5px;color:#7d6a6e;line-height:1.6}
.meta{display:flex;justify-content:space-between;align-items:center;margin-top:12px;font-size:12px;color:#94807f}.level{font-weight:800;color:var(--rose-dark)}
.lesson{background:#fff;border:1px solid #eddede;border-radius:22px;padding:20px;margin-bottom:16px;display:flex;gap:16px;align-items:center}
.lesson-num{width:48px;height:48px;flex:0 0 48px;border-radius:16px;background:var(--soft);color:var(--rose-dark);display:grid;place-items:center;font-weight:800;font-size:18px}
.lesson h4{font-size:17px}.lesson p{font-size:13.5px;color:#7d6a6e;margin-top:4px}
.progress{height:8px;background:#f0e2e3;border-radius:999px;margin-top:10px;overflow:hidden}.progress i{display:block;height:100%;background:linear-gradient(90deg,var(--rose),var(--gold))}
.auth{min-height:100vh;display:grid;place-items:center;padding:24px;background:linear-gradient(135deg,#f8e8ea,#fbf6f1 60%,#f3dede)}
.auth-card{width:100%;max-width:420px;background:#fff;border-radius:28px;padding:34px;box-shadow:0 25px 60px rgba(142,74,85,.16);text-align:center}
.auth-card .logo{margin:auto}.auth-card h2{font-family:'Amiri',serif;font-size:30px;color:var(--rose-dark);margin:14px 0 6px}
.auth-card p{color:#8a7378;font-size:14px;margin-bottom:22px}
.field{margin-bottom:14px;text-align:right}label{display:block;font-size:13px;font-weight:700;margin-bottom:6px;color:#6d5a5f}
input{width:100%;padding:13px 15px;border:1.5px solid #e8d8d8;border-radius:14px;font:inherit;background:#fdfaf8;outline:none;transition:.2s}
input:focus{border-color:var(--rose);background:#fff;box-shadow:0 0 0 4px rgba(183,110,121,.10)}
.auth-card .btn{width:100%;justify-content:center;margin-top:8px}.switch{margin-top:16px;font-size:13px;color:#8a7378}.switch a{color:var(--rose-dark);font-weight:800;cursor:pointer}
.hidden{display:none}.badge{background:var(--gold);color:#fff;font-size:10px;padding:3px 8px;border-radius:999px;margin-inline-start:6px}
.modal{position:fixed;inset:0;background:rgba(59,47,51,.45);display:none;place-items:center;padding:20px;z-index:50}
.modal.open{display:grid}
.modal-card{background:#fff;border-radius:26px;max-width:680px;width:100%;max-height:88vh;overflow:auto;padding:26px;position:relative}
.close{position:absolute;top:14px;left:14px;border:0;background:var(--soft);width:36px;height:36px;border-radius:50%;cursor:pointer;font-size:16px}
.video{height:240px;border-radius:18px;background:linear-gradient(135deg,#8e4a55,#b76e79);display:grid;place-items:center;color:#fff;font-size:60px;margin-bottom:18px}
.steps{counter-reset:s}.steps li{list-style:none;background:#fdf8f6;border:1px solid #f0e0e1;border-radius:16px;padding:14px 16px;margin-bottom:10px;display:flex;gap:12px;align-items:flex-start}
.steps li:before{counter-increment:s;content:counter(s);flex:0 0 30px;height:30px;border-radius:50%;background:var(--rose);color:#fff;display:grid;place-items:center;font-weight:800;font-size:13px}
.materials{display:flex;flex-wrap:wrap;gap:8px;margin:14px 0 18px}
.materials span{background:#fff;border:1px solid #eadad9;padding:8px 12px;border-radius:999px;font-size:13px;font-weight:700}
.notif{position:fixed;top:76px;left:20px;width:min(340px,90vw);background:#fff;border:1px solid #eadad9;border-radius:20px;box-shadow:0 20px 50px rgba(59,47,51,.18);padding:14px;z-index:40;display:none}
.notif.open{display:block}
.notif-item{padding:10px;border-bottom:1px solid #f2e6e7;font-size:13.5px}.notif-item:last-child{border:0}
@media(max-width:820px){.hero{grid-template-columns:1fr;padding:26px}.hero h2{font-size:30px}.stats{grid-template-columns:repeat(2,1fr)}nav{display:none}.userchip span.name{display:none}}
</style>
</head>
<body>

<div id="authScreen" class="screen active">
 <div class="auth"><div class="auth-card">
  <div class="logo">أ</div><h2>المصممة أم يزن</h2>
  <p>تطبيق الكروشيه الحديث: تصاميم، طرق نسج، ودروس خطوة بخطوة</p>
  <div id="loginForm">
   <div class="field"><label>البريد الإلكتروني أو رقم الجوال</label><input id="loginUser" placeholder="example@email.com"></div>
   <div class="field"><label>كلمة المرور</label><input id="loginPass" type="password" placeholder="••••••••"></div>
   <button class="btn btn-primary" onclick="login()">تسجيل الدخول</button>
   <div class="switch">ليس لديك حساب؟ <a onclick="showSignup()">إنشاء حساب جديد</a></div>
  </div>
  <div id="signupForm" class="hidden">
   <div class="field"><label>الاسم</label><input id="signupName" placeholder="اسمك"></div>
   <div class="field"><label>البريد الإلكتروني</label><input id="signupEmail" placeholder="example@email.com"></div>
   <div class="field"><label>كلمة المرور</label><input id="signupPass" type="password" placeholder="••••••••"></div>
   <button class="btn btn-primary" onclick="signup()">إنشاء الحساب</button>
   <div class="switch">لديك حساب؟ <a onclick="showLogin()">تسجيل الدخول</a></div>
  </div>
 </div></div>
</div>

<div id="appScreen" class="screen">
<header><div class="nav">
 <div class="brand"><div class="logo">أ</div><div><h1>المصممة أم يزن</h1><small>عالم الكروشيه الحديث</small></div></div>
 <nav>
  <button class="navbtn active" onclick="go('home',this)">الرئيسية</button>
  <button class="navbtn" onclick="go('designs',this)">التصاميم</button>
  <button class="navbtn" onclick="go('lessons',this)">طرق النسج</button>
  <button class="navbtn" onclick="go('favorites',this)">المفضلة</button>
  <button class="navbtn" onclick="go('profile',this)">حسابي</button>
 </nav>
 <div style="display:flex;gap:8px;align-items:center">
  <button class="bell" onclick="toggleNotif()">🔔<span class="dot"></span></button>
  <div class="userchip"><div class="avatar" id="avatar">أ</div><span class="name" id="userName">زائرة</span></div>
 </div>
</div></header>

<div class="notif" id="notifBox">
 <b style="display:block;margin-bottom:8px">الإشعارات</b>
 <div class="notif-item">🧶 أُضيف تصميم جديد: حقيبة كروشيه عصرية.</div>
 <div class="notif-item">🎬 درس جديد: الدائرة السحرية خطوة بخطوة.</div>
 <div class="notif-item">⭐ أضفتِ شال مفتوح أنيق إلى المفضلة.</div>
</div>

<main>
 <section id="home" class="page active">
  <div class="hero"><div>
   <span class="tag">جديد هذا الأسبوع</span>
   <h2>تعلّمي الكروشيه<br>بأناقة وإتقان</h2>
   <p>تصاميم عصرية، شرح مبسط خطوة بخطوة، وطرق نسج حديثة تناسب المبتدئات والمحترفات.</p>
   <button class="btn btn-primary" onclick="go('lessons',document.querySelectorAll('.navbtn')[2])">ابدئي الدرس الأول</button>
   <button class="btn btn-ghost" onclick="go('designs',document.querySelectorAll('.navbtn')[1])">استكشفي التصاميم</button>
  </div><div class="hero-art"><div class="hook">🧶</div></div></div>
  <div class="stats"><div class="stat"><b>120+</b><span>تصميم حديث</span></div><div class="stat"><b>45</b><span>درس تعليمي</span></div><div class="stat"><b>18</b><span>طريقة نسج</span></div><div class="stat"><b>4.9★</b><span>تقييم المتابعات</span></div></div>
  <div class="section-title"><h3>تصاميم مقترحة لك</h3><a onclick="go('designs',document.querySelectorAll('.navbtn')[1])">عرض الكل</a></div>
  <div class="grid" id="homeCards"></div>
  <div class="section-title" style="margin-top:34px"><h3>تابعي تعلّمك</h3></div>
  <div class="lesson"><div class="lesson-num">1</div><div style="flex:1"><h4>أساسيات الخيط والإبرة <span class="badge">مبتدئة</span></h4><p>تعرّفي على أنواع الخيوط وأحجام الإبر وكيفية الإمساك الصحيح بالخيط.</p><div class="progress"><i style="width:65%"></i></div></div><button class="btn btn-ghost" onclick="openLesson(1)">متابعة</button></div>
 </section>

 <section id="designs" class="page">
  <div class="section-title"><h3>تصاميم حديثة</h3><span class="tag">تُحدّث أسبوعيًا</span></div>
  <div class="grid" id="designCards"></div>
 </section>

 <section id="lessons" class="page">
  <div class="section-title"><h3>طرق النسج خطوة بخطوة</h3><span class="tag">شرح مبسط</span></div>
  <div id="lessonList"></div>
 </section>

 <section id="favorites" class="page">
  <div class="section-title"><h3>تصاميمي المفضلة</h3><span class="tag" id="favCount">0</span></div>
  <div class="grid" id="favCards"></div>
 </section>

 <section id="profile" class="page">
  <div class="section-title"><h3>حسابي</h3></div>
  <div class="card" style="padding:24px;display:flex;gap:18px;align-items:center">
   <div class="avatar" style="width:64px;height:64px;font-size:22px" id="profileAvatar">أ</div>
   <div><h3 id="profileName">زائرة</h3><p style="color:#8a7378;font-size:14px">عضوة في تطبيق المصممة أم يزن</p></div>
  </div>
  <div class="stats" style="margin-top:18px">
   <div class="stat"><b id="favStat">0</b><span>تصاميم محفوظة</span></div>
   <div class="stat"><b>12</b><span>درس مكتمل</span></div>
   <div class="stat"><b>2</b><span>مشاريع جارية</span></div>
   <div class="stat"><b>مبتدئة</b><span>مستواك</span></div>
  </div>
  <button class="btn btn-ghost" style="margin-top:18px" onclick="logout()">تسجيل الخروج</button>
 </section>
</main>
</div>

<div class="modal" id="designModal"><div class="modal-card">
 <button class="close" onclick="closeModal()">✕</button>
 <div id="modalContent"></div>
</div></div>

<script>
const designs=[
 {id:1,icon:'👜',cls:'t1',tag:'حقيبة',title:'حقيبة كروشيه عصرية',desc:'حقيبة يد أنيقة بخطوة بسيطة، مناسبة للخروج والجامعة.',level:'متوسطة',time:'4 ساعات',materials:['خيط قطني 3mm','إبرة 3.5mm','مقص','دبابيس','حقيبة بطانة'],steps:['نبدأ بسلسلة 31 غرزة هواء.','ننسج الصف الأول بغرزة منفردة.','نكرر الصفوف حتى الوصول للطول المطلوب.','نطوي القطعة ونخيط الجانبين.','نضيف المقبض ونخفي الخيوط.']},
 {id:2,icon:'🧣',cls:'t2',tag:'شتوي',title:'شال مفتوح أنيق',desc:'شال ناعم بغرزة مفتوحة وسهلة، مناسب للمبتدئات.',level:'مبتدئة',time:'3 ساعات',materials:['خيط صوف ناعم','إبرة 4mm','مقص'],steps:['نبدأ بسلسلة 41 غرزة هواء.','ننسج غرزة مزدوجة في كل سلسلة.','نكرر حتى الطول المطلوب.','ننهي الصف ونخفي الخيط.']},
 {id:3,icon:'🌸',cls:'t3',tag:'ديكور',title:'زهرة كروشيه ثلاثية الأبعاد',desc:'زهرة جميلة للحقائب والمفارش وهدايا المناسبات.',level:'مبتدئة',time:'ساعة',materials:['خيط قطني ملون','إبرة 2.5mm','إبرة خياطة'],steps:['نبدأ بدائرة سحرية من 6 غرز.','نضاعف الغرز في الصف الثاني.','نصنع أوراق الزهرة بغرزات طويلة.','نثبت الزهرة ونخفي الخيوط.']},
 {id:4,icon:'👶',cls:'t4',tag:'أطفال',title:'بلوزة بيبي ناعمة',desc:'تصميم هادئ بخيوط قطنية مريحة للأطفال.',level:'متوسطة',time:'8 ساعات',materials:['خيط قطني ناعم','إبرة 3mm','أزرار صغيرة'],steps:['نبدأ من الأكمام بسلسلة مناسبة.','ننسج جسم البلوزة بغرزات متساوية.','نضيف فتحات الأزرار.','نجمع القطع ونخيطها.']},
 {id:5,icon:'🧸',cls:'t5',tag:'أميغورومي',title:'دبدوب أميغورومي',desc:'دبدوب لطيف بخيوط قطنية وتعليم واضح للتجميع.',level:'متوسطة',time:'5 ساعات',materials:['خيط قطني','إبرة 2.5mm','حشوة ألياف','عيون أمان'],steps:['نصنع الرأس بالدائرة السحرية.','ننسج الجسم واليدين والقدمين.','نحشئ القطع تدريجيًا.','نجمع القطع ونثبت العيون.']},
 {id:6,icon:'🪴',cls:'t6',tag:'ديكور',title:'حامل أصص عصري',desc:'تصميم عملي يضيف لمسة يدوية جميلة للمنزل.',level:'مبتدئة',time:'ساعتان',materials:['حبل قطني','إبرة 5mm','أصيص'],steps:['نبدأ بسلسلة مناسبة لقاعدة الأصيص.','ننسج جدار الحامل بغرزات متساوية.','نضيف الأشرطة العلوية.','نجرّب الحامل مع الأصيص.']}
];
const lessons=[
 {n:1,t:'أساسيات الخيط والإبرة',d:'اختيار الخيط، حجم الإبرة، وطريقة الإمساك الصحيح.',p:65,steps:['اختاري خيطًا قطنيًا سهلًا للمبتدئات.','اختاري إبرة مناسبة لحجم الخيط.','أمسكي الإبرة بشكل مريح.','تدربي على شد الخيط بشكل متساوٍ.']},
 {n:2,t:'سلسلة الهواء',d:'أول غرزة يجب تعلمها، مع طريقة العد الصحيح للسلاسل.',p:100,steps:['اعملي عقدة بداية.','مرري الخيط فوق الإبرة.','اسحبي الخيط عبر العقدة.','كرري الحركة حتى تحصلي على العدد المطلوب.']},
 {n:3,t:'الغرزة المنفردة',d:'أساس معظم التصاميم، مع نصائح للحفاظ على تساوي الغرزات.',p:40,steps:['أدخلي الإبرة في الغرزة.','اسحبي خيطًا جديدًا.','مرري الخيط عبر الغرزتين الموجودتين.','كرري حتى نهاية الصف.']},
 {n:4,t:'الغرزة المزدوجة',d:'طريقة النسج الصحيحة وزيادة ارتفاع القطعة بسرعة.',p:0,steps:['مرري الخيط فوق الإبرة.','أدخلي الإبرة في الغرزة.','اسحبي خيطًا جديدًا.','أكملي الغرزة على مراحل.']},
 {n:5,t:'الغرزة الشلالية',d:'غرزة مميزة تعطي مظهرًا أنيقًا للشالات والبطانيات.',p:0,steps:['اعملي سلسلة هواء.','اسحبي الخيط عبر عدة حلقات.','أكملي الغرزة بمراحل.','حافظي على الشد المتساوي.']},
 {n:6,t:'الدائرة السحرية',d:'أساس أميغورومي والدوائر المغلقة بدون فتحة في المنتصف.',p:0,steps:['اعملي حلقة كبيرة بالخيط.','أدخلي الإبرة داخل الحلقة.','اعملي سلسلة هواء ثم غرزات منفردة.','اسحبي طرف الخيط لإغلاق الدائرة.']},
 {n:7,t:'الزيادة والنقصان',d:'كيف تشكّلين القطع والدوائر والزوايا بسهولة.',p:0,steps:['للزيادة: انسجي غرزتين في نفس الغرزة.','للنقصان: اجمعي غرزتين في غرزة واحدة.','راقبي عدد الغرزات في كل صف.','طبّقي النمط حسب التصميم.']},
 {n:8,t:'تجميع القطع وإخفاء الخيوط',d:'خطوات التشطيب النهائي لمظهر احترافي ونظيف.',p:0,steps:['رتبي القطع قبل الخياطة.','استخدمي إبرة خياطة وخيطًا مطابقًا.','اخيطي القطع من الخلف.','أخفي الأطراف داخل القطعة.']}
];
let favs=[];let user='زائرة';
function card(x){const isFav=favs.includes(x.id);return `<div class="card" onclick="openDesign(${x.id})"><div class="thumb ${x.cls}">${x.icon}<button class="fav" onclick="event.stopPropagation();toggleFav(${x.id})">${isFav?'❤️':'🤍'}</button></div><div class="card-body"><span class="tag">${x.tag}</span><h4>${x.title}</h4><p>${x.desc}</p><div class="meta"><span class="level">${x.level}</span><span>⏱ ${x.time}</span></div></div></div>`}
function renderAll(){document.getElementById('homeCards').innerHTML=designs.slice(0,3).map(card).join('');document.getElementById('designCards').innerHTML=designs.map(card).join('');document.getElementById('favCards').innerHTML=favs.length?designs.filter(d=>favs.includes(d.id)).map(card).join(''):'<p style="color:#8a7378">لا توجد تصاميم في المفضلة بعد. اضغطي 🤍 على أي تصميم لحفظه.</p>';document.getElementById('favCount').textContent=favs.length;document.getElementById('favStat').textContent=favs.length}
function renderLessons(){document.getElementById('lessonList').innerHTML=lessons.map(l=>`<div class="lesson"><div class="lesson-num">${l.n}</div><div style="flex:1"><h4>${l.t}</h4><p>${l.d}</p><div class="progress"><i style="width:${l.p}%"></i></div></div><button class="btn btn-ghost" onclick="openLesson(${l.n})">${l.p?'متابعة':'ابدئي'}</button></div>`).join('')}
function go(id,btn){document.querySelectorAll('.page').forEach(p=>p.classList.remove('active'));document.getElementById(id).classList.add('active');document.querySelectorAll('.navbtn').forEach(b=>b.classList.remove('active'));if(btn)btn.classList.add('active');window.scrollTo({top:0,behavior:'smooth'})}
function openDesign(id){const d=designs.find(x=>x.id===id);document.getElementById('modalContent').innerHTML=`<div class="thumb ${d.cls}" style="border-radius:18px;margin-bottom:16px">${d.icon}</div><span class="tag">${d.tag}</span><h2 style="font-family:'Amiri',serif;color:var(--rose-dark);margin:8px 0">${d.title}</h2><p style="color:#7d6a6e">${d.desc}</p><div class="meta" style="margin:10px 0 16px"><span class="level">${d.level}</span><span>⏱ ${d.time}</span></div><div class="video">▶️</div><h4>المواد المطلوبة</h4><div class="materials">${d.materials.map(m=>`<span>${m}</span>`).join('')}</div><h4>الخطوات</h4><ol class="steps">${d.steps.map(s=>`<li>${s}</li>`).join('')}</ol><button class="btn btn-primary" style="margin-top:14px" onclick="toggleFav(${d.id});closeModal()">${favs.includes(d.id)?'إزالة من المفضلة':'حفظ في المفضلة'}</button>`;document.getElementById('designModal').classList.add('open')}
function openLesson(n){const l=lessons.find(x=>x.n===n);document.getElementById('modalContent').innerHTML=`<span class="tag">درس ${l.n}</span><h2 style="font-family:'Amiri',serif;color:var(--rose-dark);margin:8px 0">${l.t}</h2><p style="color:#7d6a6e">${l.d}</p><div class="video">🎬</div><h4>خطوات الدرس</h4><ol class="steps">${l.steps.map(s=>`<li>${s}</li>`).join('')}</ol><button class="btn btn-primary" style="margin-top:14px" onclick="completeLesson(${l.n})">تم إنهاء الدرس</button>`;document.getElementById('designModal').classList.add('open')}
function completeLesson(n){const l=lessons.find(x=>x.n===n);l.p=100;renderLessons();closeModal();alert('أحسنتِ! تم تسجيل الدرس كمكتمل.')}
function closeModal(){document.getElementById('designModal').classList.remove('open')}
function toggleFav(id){const i=favs.indexOf(id);if(i>-1)favs.splice(i,1);else favs.push(id);renderAll();if(document.getElementById('designModal').classList.contains('open'))openDesign(id)}
function toggleNotif(){document.getElementById('notifBox').classList.toggle('open')}
function showSignup(){document.getElementById('loginForm').classList.add('hidden');document.getElementById('signupForm').classList.remove('hidden')}
function showLogin(){document.getElementById('signupForm').classList.add('hidden');document.getElementById('loginForm').classList.remove('hidden')}
function login(){const u=document.getElementById('loginUser').value.trim();if(!u){alert('يرجى إدخال البريد أو رقم الجوال');return}enterApp(u)}
function signup(){const n=document.getElementById('signupName').value.trim();if(!n){alert('يرجى إدخال الاسم');return}enterApp(n)}
function enterApp(name){document.getElementById('authScreen').classList.remove('active');document.getElementById('appScreen').classList.add('active');const short=name.charAt(0)||'أ';document.getElementById('userName').textContent=name;document.getElementById('profileName').textContent=name;document.getElementById('avatar').textContent=short;document.getElementById('profileAvatar').textContent=short}
function logout(){document.getElementById('appScreen').classList.remove('active');document.getElementById('authScreen').classList.add('active');showLogin()}
renderAll();renderLessons();
</script>
</body>
</html>