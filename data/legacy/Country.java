package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.read;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Country.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\nR\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0018\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/data/legacy/Country;", "", "code", "", "name", "phonePrefixes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getName", "getPhonePrefixes", "()Ljava/util/List;", "mFlagResId", "", "setFlagResId", "", "resId", "getFlagResId", "normalizedLowercaseName", "getNormalizedLowercaseName", "phonePrefixLabel", "getPhonePrefixLabel", "flagResName", "getFlagResName$annotations", "()V", "getFlagResName", "splitByPrefix", "equals", "", Request.JsonKeys.OTHER, "hashCode", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class Country {
    private final String code;
    private int mFlagResId;
    private final String name;
    private final List<String> phonePrefixes;

    public static /* synthetic */ void getFlagResName$annotations() {
    }

    public Country(String code, String name, List<String> list) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.code = code;
        this.name = name;
        this.phonePrefixes = list;
        this.mFlagResId = -1;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPhonePrefixes() {
        return this.phonePrefixes;
    }

    public final void setFlagResId(int resId) {
        this.mFlagResId = resId;
    }

    /* renamed from: getFlagResId, reason: from getter */
    public final int getMFlagResId() {
        return this.mFlagResId;
    }

    public final String getNormalizedLowercaseName() {
        String lowerCase = this.name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return read.normalize(lowerCase);
    }

    public final String getPhonePrefixLabel() {
        String str;
        List<String> list = this.phonePrefixes;
        if (list == null || (str = (String) CollectionsKt.getOrNull(list, 0)) == null) {
            str = "";
        }
        return "(" + str + ") " + this.name;
    }

    public final String getFlagResName() {
        String lowerCase = this.code.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return "flag_" + lowerCase;
    }

    public final List<Country> splitByPrefix() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.phonePrefixes;
        if (list != null && !list.isEmpty()) {
            for (String str : this.phonePrefixes) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                arrayList.add(new Country(this.code, this.name, arrayList2));
            }
        }
        return arrayList;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof Country)) {
            return false;
        }
        Country country = (Country) other;
        if (!Intrinsics.areEqual(this.code, country.code) || !Intrinsics.areEqual(this.name, country.name)) {
            return false;
        }
        List<String> list = this.phonePrefixes;
        List sorted = list != null ? CollectionsKt.sorted(list) : null;
        List<String> list2 = country.phonePrefixes;
        return read.contentEquals(sorted, list2 != null ? CollectionsKt.sorted(list2) : null);
    }

    public int hashCode() {
        int hashCode = this.code.hashCode() + this.name.hashCode();
        List<String> list = this.phonePrefixes;
        int i = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                i += ((String) it.next()).hashCode();
            }
        }
        return hashCode + i;
    }
}
