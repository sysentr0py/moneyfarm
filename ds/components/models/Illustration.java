package com.moneyfarm.ds.components.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Illustration.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/components/models/Illustration;", "", "Drawable", "Icon", "Url", "Lcom/moneyfarm/ds/components/models/Illustration$Drawable;", "Lcom/moneyfarm/ds/components/models/Illustration$Icon;", "Lcom/moneyfarm/ds/components/models/Illustration$Url;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface Illustration {

    /* compiled from: Illustration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/components/models/Illustration$Drawable;", "Lcom/moneyfarm/ds/components/models/Illustration;", "res", "", "constructor-impl", "(I)I", "getRes", "()I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes9.dex */
    public static final class Drawable implements Illustration {
        private final int res;

        /* renamed from: box-impl */
        public static final /* synthetic */ Drawable m11291boximpl(int i) {
            return new Drawable(i);
        }

        /* renamed from: constructor-impl */
        public static int m11292constructorimpl(int i) {
            return i;
        }

        /* renamed from: equals-impl */
        public static boolean m11293equalsimpl(int i, Object obj) {
            return (obj instanceof Drawable) && i == ((Drawable) obj).m11297unboximpl();
        }

        /* renamed from: equals-impl0 */
        public static final boolean m11294equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* renamed from: hashCode-impl */
        public static int m11295hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* renamed from: toString-impl */
        public static String m11296toStringimpl(int i) {
            return "Drawable(res=" + i + ")";
        }

        public boolean equals(Object obj) {
            return m11293equalsimpl(this.res, obj);
        }

        public int hashCode() {
            return m11295hashCodeimpl(this.res);
        }

        public String toString() {
            return m11296toStringimpl(this.res);
        }

        /* renamed from: unbox-impl */
        public final /* synthetic */ int m11297unboximpl() {
            return this.res;
        }

        private /* synthetic */ Drawable(int i) {
            this.res = i;
        }

        public final int getRes() {
            return this.res;
        }
    }

    /* compiled from: Illustration.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ds/components/models/Illustration$Icon;", "Lcom/moneyfarm/ds/components/models/Illustration;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "constructor-impl", "(Lcom/moneyfarm/ds/IconInterface;)Lcom/moneyfarm/ds/IconInterface;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/ds/IconInterface;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/ds/IconInterface;)Ljava/lang/String;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes9.dex */
    public static final class Icon implements Illustration {
        private final IconInterface icon;

        /* renamed from: box-impl */
        public static final /* synthetic */ Icon m11298boximpl(IconInterface iconInterface) {
            return new Icon(iconInterface);
        }

        /* renamed from: constructor-impl */
        public static IconInterface m11299constructorimpl(IconInterface icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            return icon;
        }

        /* renamed from: equals-impl */
        public static boolean m11300equalsimpl(IconInterface iconInterface, Object obj) {
            return (obj instanceof Icon) && Intrinsics.areEqual(iconInterface, ((Icon) obj).m11304unboximpl());
        }

        /* renamed from: equals-impl0 */
        public static final boolean m11301equalsimpl0(IconInterface iconInterface, IconInterface iconInterface2) {
            return Intrinsics.areEqual(iconInterface, iconInterface2);
        }

        /* renamed from: hashCode-impl */
        public static int m11302hashCodeimpl(IconInterface iconInterface) {
            return iconInterface.hashCode();
        }

        /* renamed from: toString-impl */
        public static String m11303toStringimpl(IconInterface iconInterface) {
            return "Icon(icon=" + iconInterface + ")";
        }

        public boolean equals(Object obj) {
            return m11300equalsimpl(this.icon, obj);
        }

        public int hashCode() {
            return m11302hashCodeimpl(this.icon);
        }

        public String toString() {
            return m11303toStringimpl(this.icon);
        }

        /* renamed from: unbox-impl */
        public final /* synthetic */ IconInterface m11304unboximpl() {
            return this.icon;
        }

        private /* synthetic */ Icon(IconInterface iconInterface) {
            this.icon = iconInterface;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }
    }

    /* compiled from: Illustration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/components/models/Illustration$Url;", "Lcom/moneyfarm/ds/components/models/Illustration;", "url", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes9.dex */
    public static final class Url implements Illustration {
        private final String url;

        /* renamed from: box-impl */
        public static final /* synthetic */ Url m11305boximpl(String str) {
            return new Url(str);
        }

        /* renamed from: constructor-impl */
        public static String m11306constructorimpl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        /* renamed from: equals-impl */
        public static boolean m11307equalsimpl(String str, Object obj) {
            return (obj instanceof Url) && Intrinsics.areEqual(str, ((Url) obj).m11311unboximpl());
        }

        /* renamed from: equals-impl0 */
        public static final boolean m11308equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl */
        public static int m11309hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl */
        public static String m11310toStringimpl(String str) {
            return "Url(url=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m11307equalsimpl(this.url, obj);
        }

        public int hashCode() {
            return m11309hashCodeimpl(this.url);
        }

        public String toString() {
            return m11310toStringimpl(this.url);
        }

        /* renamed from: unbox-impl */
        public final /* synthetic */ String m11311unboximpl() {
            return this.url;
        }

        private /* synthetic */ Url(String str) {
            this.url = str;
        }

        public final String getUrl() {
            return this.url;
        }
    }
}
