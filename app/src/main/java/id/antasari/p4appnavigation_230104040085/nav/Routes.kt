package id.antasari.p4appnavigation_230104040085.nav

sealed class Route(val path: String) {
    object Home : Route("home")
    object ActivityA : Route("activity_a")
    object ActivityB : Route("activity_b")
    object ActivityC : Route("activity_c")
    object ActivityD : Route("activity_d")
    object BackStep1 : Route("back_step1")
    object BackStep2 : Route("back_step2")
    object BackStep3 : Route("back_step3")
    object Hub : Route("hub")
    object FragmentDemo : Route("fragment_demo")
    object IntentDemo : Route("intent_demo")
    object Result : Route("result")
}
