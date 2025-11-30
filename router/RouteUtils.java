package com.moneyfarm.router;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: RouteUtils.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/router/RouteUtils;", "", "<init>", "()V", "SUPPORTED_SCHEMES", "", "", "getSUPPORTED_SCHEMES", "()Ljava/util/Set;", "paramsFromQueryString", "", "Lkotlin/Pair;", "queryString", "(Ljava/lang/String;)[Lkotlin/Pair;", "getUri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "url", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RouteUtils {
    public static final RouteUtils INSTANCE = new RouteUtils();
    private static final Set<String> SUPPORTED_SCHEMES = SetsKt.setOf((Object[]) new String[]{"deeplink", "modal"});
    public static final int $stable = 8;

    private RouteUtils() {
    }

    public final Set<String> getSUPPORTED_SCHEMES() {
        return SUPPORTED_SCHEMES;
    }

    public final Pair<String, String>[] paramsFromQueryString(String queryString) {
        List split$default;
        String str;
        List split$default2;
        String str2;
        List createListBuilder = CollectionsKt.createListBuilder();
        if (queryString != null) {
            String str3 = queryString;
            if (str3.length() > 0 && !StringsKt.contains$default((CharSequence) str3, (CharSequence) "?", false, 2, (Object) null)) {
                queryString = "?" + queryString;
            }
            if (queryString != null && (split$default = StringsKt.split$default((CharSequence) queryString, new String[]{"?"}, false, 0, 6, (Object) null)) != null && (str = (String) CollectionsKt.getOrNull(split$default, 1)) != null && (split$default2 = StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = split$default2.iterator();
                while (it.hasNext()) {
                    List split$default3 = StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                    String str4 = (String) CollectionsKt.getOrNull(split$default3, 0);
                    Pair pair = (str4 == null || (str2 = (String) CollectionsKt.getOrNull(split$default3, 1)) == null) ? null : TuplesKt.to(str4, str2);
                    Boolean valueOf = pair != null ? Boolean.valueOf(createListBuilder.add(pair)) : null;
                    if (valueOf != null) {
                        arrayList.add(valueOf);
                    }
                }
            }
        }
        return (Pair[]) CollectionsKt.build(createListBuilder).toArray(new Pair[0]);
    }

    public final Uri getUri(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<T> it = SUPPORTED_SCHEMES.iterator();
        while (it.hasNext()) {
            url = StringsKt.removePrefix(url, (CharSequence) (DomExceptionUtils.SEPARATOR + ((String) it.next())));
        }
        Uri parse = Uri.parse(IConstantsKt.HTTPS_SCHEMA + context.getString(R.string.host_app) + context.getString(R.string.deep_link) + ((Object) url));
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }
}
