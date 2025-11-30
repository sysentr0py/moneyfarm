package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateRecurringPaymentOrderMainScreenState.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ4\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState;", "", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry;", "ctaLabelKey", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "getCtaLabelKey-JxLJQgU", "component1", "component1-JxLJQgU", "component2", "component3", "component3-JxLJQgU", "copy", "copy-pq1MwxA", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "SummaryEntry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UpdateRecurringPaymentOrderMainScreenState {
    public static final int $stable = 8;
    private final String ctaLabelKey;
    private final List<SummaryEntry> entries;
    private final String titleKey;

    public /* synthetic */ UpdateRecurringPaymentOrderMainScreenState(String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: copy-pq1MwxA$default, reason: not valid java name */
    public static /* synthetic */ UpdateRecurringPaymentOrderMainScreenState m18249copypq1MwxA$default(UpdateRecurringPaymentOrderMainScreenState updateRecurringPaymentOrderMainScreenState, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateRecurringPaymentOrderMainScreenState.titleKey;
        }
        if ((i & 2) != 0) {
            list = updateRecurringPaymentOrderMainScreenState.entries;
        }
        if ((i & 4) != 0) {
            str2 = updateRecurringPaymentOrderMainScreenState.ctaLabelKey;
        }
        return updateRecurringPaymentOrderMainScreenState.m18252copypq1MwxA(str, list, str2);
    }

    /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    public final List<SummaryEntry> component2() {
        return this.entries;
    }

    /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
    public final String getCtaLabelKey() {
        return this.ctaLabelKey;
    }

    /* renamed from: copy-pq1MwxA, reason: not valid java name */
    public final UpdateRecurringPaymentOrderMainScreenState m18252copypq1MwxA(String titleKey, List<SummaryEntry> entries, String ctaLabelKey) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(ctaLabelKey, "ctaLabelKey");
        return new UpdateRecurringPaymentOrderMainScreenState(titleKey, entries, ctaLabelKey, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateRecurringPaymentOrderMainScreenState)) {
            return false;
        }
        UpdateRecurringPaymentOrderMainScreenState updateRecurringPaymentOrderMainScreenState = (UpdateRecurringPaymentOrderMainScreenState) other;
        return MfSSmithersKey.m12706equalsimpl0(this.titleKey, updateRecurringPaymentOrderMainScreenState.titleKey) && Intrinsics.areEqual(this.entries, updateRecurringPaymentOrderMainScreenState.entries) && MfSSmithersKey.m12706equalsimpl0(this.ctaLabelKey, updateRecurringPaymentOrderMainScreenState.ctaLabelKey);
    }

    public int hashCode() {
        return (((MfSSmithersKey.m12707hashCodeimpl(this.titleKey) * 31) + this.entries.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.ctaLabelKey);
    }

    public String toString() {
        return "UpdateRecurringPaymentOrderMainScreenState(titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", entries=" + this.entries + ", ctaLabelKey=" + MfSSmithersKey.m12708toStringimpl(this.ctaLabelKey) + ")";
    }

    private UpdateRecurringPaymentOrderMainScreenState(String titleKey, List<SummaryEntry> entries, String ctaLabelKey) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(ctaLabelKey, "ctaLabelKey");
        this.titleKey = titleKey;
        this.entries = entries;
        this.ctaLabelKey = ctaLabelKey;
    }

    /* renamed from: getCtaLabelKey-JxLJQgU, reason: not valid java name */
    public final String m18253getCtaLabelKeyJxLJQgU() {
        return this.ctaLabelKey;
    }

    public final List<SummaryEntry> getEntries() {
        return this.entries;
    }

    /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
    public final String m18254getTitleKeyJxLJQgU() {
        return this.titleKey;
    }

    /* compiled from: UpdateRecurringPaymentOrderMainScreenState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry;", "", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "value", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getValue", "()Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;", "component1", "component1-JxLJQgU", "component2", "copy", "copy-rcJrKQc", "(Ljava/lang/String;Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;)Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SummaryEntry {
        public static final int $stable = 8;
        private final String labelKey;
        private final Value value;

        public /* synthetic */ SummaryEntry(String str, Value value, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, value);
        }

        /* renamed from: copy-rcJrKQc$default, reason: not valid java name */
        public static /* synthetic */ SummaryEntry m18255copyrcJrKQc$default(SummaryEntry summaryEntry, String str, Value value, int i, Object obj) {
            if ((i & 1) != 0) {
                str = summaryEntry.labelKey;
            }
            if ((i & 2) != 0) {
                value = summaryEntry.value;
            }
            return summaryEntry.m18257copyrcJrKQc(str, value);
        }

        /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
        public final String getLabelKey() {
            return this.labelKey;
        }

        /* renamed from: component2, reason: from getter */
        public final Value getValue() {
            return this.value;
        }

        /* renamed from: copy-rcJrKQc, reason: not valid java name */
        public final SummaryEntry m18257copyrcJrKQc(String labelKey, Value value) {
            Intrinsics.checkNotNullParameter(labelKey, "labelKey");
            Intrinsics.checkNotNullParameter(value, "value");
            return new SummaryEntry(labelKey, value, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SummaryEntry)) {
                return false;
            }
            SummaryEntry summaryEntry = (SummaryEntry) other;
            return MfSSmithersKey.m12706equalsimpl0(this.labelKey, summaryEntry.labelKey) && Intrinsics.areEqual(this.value, summaryEntry.value);
        }

        public int hashCode() {
            return (MfSSmithersKey.m12707hashCodeimpl(this.labelKey) * 31) + this.value.hashCode();
        }

        public String toString() {
            return "SummaryEntry(labelKey=" + MfSSmithersKey.m12708toStringimpl(this.labelKey) + ", value=" + this.value + ")";
        }

        private SummaryEntry(String labelKey, Value value) {
            Intrinsics.checkNotNullParameter(labelKey, "labelKey");
            Intrinsics.checkNotNullParameter(value, "value");
            this.labelKey = labelKey;
            this.value = value;
        }

        /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name */
        public final String m18258getLabelKeyJxLJQgU() {
            return this.labelKey;
        }

        public final Value getValue() {
            return this.value;
        }

        /* compiled from: UpdateRecurringPaymentOrderMainScreenState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;", "", "Raw", "I18n", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value$I18n;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value$Raw;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface Value {

            /* compiled from: UpdateRecurringPaymentOrderMainScreenState.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value$Raw;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;", "value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class Raw implements Value {
                private final String value;

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ Raw m18267boximpl(String str) {
                    return new Raw(str);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static String m18268constructorimpl(String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    return value;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m18269equalsimpl(String str, Object obj) {
                    return (obj instanceof Raw) && Intrinsics.areEqual(str, ((Raw) obj).m18273unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m18270equalsimpl0(String str, String str2) {
                    return Intrinsics.areEqual(str, str2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m18271hashCodeimpl(String str) {
                    return str.hashCode();
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m18272toStringimpl(String str) {
                    return "Raw(value=" + str + ")";
                }

                public boolean equals(Object obj) {
                    return m18269equalsimpl(this.value, obj);
                }

                public int hashCode() {
                    return m18271hashCodeimpl(this.value);
                }

                public String toString() {
                    return m18272toStringimpl(this.value);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ String m18273unboximpl() {
                    return this.value;
                }

                private /* synthetic */ Raw(String str) {
                    this.value = str;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* compiled from: UpdateRecurringPaymentOrderMainScreenState.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value$I18n;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState$SummaryEntry$Value;", "key", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class I18n implements Value {
                private final String key;

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ I18n m18259boximpl(String str) {
                    return new I18n(str);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static String m18260constructorimpl(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return key;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m18261equalsimpl(String str, Object obj) {
                    return (obj instanceof I18n) && MfSSmithersKey.m12706equalsimpl0(str, ((I18n) obj).m18266unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m18262equalsimpl0(String str, String str2) {
                    return MfSSmithersKey.m12706equalsimpl0(str, str2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m18263hashCodeimpl(String str) {
                    return MfSSmithersKey.m12707hashCodeimpl(str);
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m18264toStringimpl(String str) {
                    return "I18n(key=" + MfSSmithersKey.m12708toStringimpl(str) + ")";
                }

                public boolean equals(Object obj) {
                    return m18261equalsimpl(this.key, obj);
                }

                public int hashCode() {
                    return m18263hashCodeimpl(this.key);
                }

                public String toString() {
                    return m18264toStringimpl(this.key);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ String m18266unboximpl() {
                    return this.key;
                }

                private /* synthetic */ I18n(String str) {
                    this.key = str;
                }

                /* renamed from: getKey-JxLJQgU, reason: not valid java name and from getter */
                public final String getKey() {
                    return this.key;
                }
            }
        }
    }
}
