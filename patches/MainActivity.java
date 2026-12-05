package com.gumiho.simmerstreet;

import android.os.Bundle;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.BridgeWebViewClient;

public class MainActivity extends BridgeActivity {

    // Same idea as a uBlock cosmetic filter: hide the Apps Script warning bar.
    // It finds the banner by its text, then hides the outermost wrapper that
    // does not also contain the game's iframe.
    private static final String HIDE_BANNER_JS =
        "(function(){"
      + "if(window.__ssBanner)return;window.__ssBanner=true;"
      + "function hide(){"
      +   "var root=document.body||document.documentElement;if(!root)return;"
      +   "var w=document.createTreeWalker(root,NodeFilter.SHOW_TEXT);var n;"
      +   "while((n=w.nextNode())){"
      +     "if(n.nodeValue&&n.nodeValue.indexOf('created by a Google Apps Script user')!==-1){"
      +       "var el=n.parentElement;"
      +       "while(el.parentElement&&el.parentElement!==document.body&&!el.parentElement.querySelector('iframe')){el=el.parentElement;}"
      +       "el.style.setProperty('display','none','important');return;"
      +     "}"
      +   "}"
      + "}"
      + "hide();"
      + "new MutationObserver(hide).observe(document.documentElement,{childList:true,subtree:true});"
      + "})();";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bridge.setWebViewClient(new BridgeWebViewClient(bridge) {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                view.evaluateJavascript(HIDE_BANNER_JS, null);
            }
        });
    }
}
