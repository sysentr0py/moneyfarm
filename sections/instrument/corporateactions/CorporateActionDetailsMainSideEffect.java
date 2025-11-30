package com.moneyfarm.sections.instrument.corporateactions;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionDetailsMainSideEffect.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect;", "", "OpenPdf", "DownloadError", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect$DownloadError;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect$OpenPdf;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface CorporateActionDetailsMainSideEffect {

    /* compiled from: CorporateActionDetailsMainSideEffect.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect$OpenPdf;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect;", "uri", "Landroid/net/Uri;", "constructor-impl", "(Landroid/net/Uri;)Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Landroid/net/Uri;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroid/net/Uri;)I", "toString", "", "toString-impl", "(Landroid/net/Uri;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class OpenPdf implements CorporateActionDetailsMainSideEffect {
        private final Uri uri;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ OpenPdf m19104boximpl(Uri uri) {
            return new OpenPdf(uri);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static Uri m19105constructorimpl(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return uri;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19106equalsimpl(Uri uri, Object obj) {
            return (obj instanceof OpenPdf) && Intrinsics.areEqual(uri, ((OpenPdf) obj).m19110unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19107equalsimpl0(Uri uri, Uri uri2) {
            return Intrinsics.areEqual(uri, uri2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19108hashCodeimpl(Uri uri) {
            return uri.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19109toStringimpl(Uri uri) {
            return "OpenPdf(uri=" + uri + ")";
        }

        public boolean equals(Object obj) {
            return m19106equalsimpl(this.uri, obj);
        }

        public int hashCode() {
            return m19108hashCodeimpl(this.uri);
        }

        public String toString() {
            return m19109toStringimpl(this.uri);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Uri m19110unboximpl() {
            return this.uri;
        }

        private /* synthetic */ OpenPdf(Uri uri) {
            this.uri = uri;
        }

        public final Uri getUri() {
            return this.uri;
        }
    }

    /* compiled from: CorporateActionDetailsMainSideEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect$DownloadError;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DownloadError implements CorporateActionDetailsMainSideEffect {
        public static final int $stable = 0;
        public static final DownloadError INSTANCE = new DownloadError();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadError)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -724303420;
        }

        public String toString() {
            return "DownloadError";
        }

        private DownloadError() {
        }
    }
}
