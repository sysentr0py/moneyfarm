package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryParentUISideEffect.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentUISideEffect;", "", "NavArgsChanged", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentUISideEffect$NavArgsChanged;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface XODiscoveryParentUISideEffect {

    /* compiled from: XODiscoveryParentUISideEffect.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentUISideEffect$NavArgsChanged;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentUISideEffect;", "value", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "constructor-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;)Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "getValue", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class NavArgsChanged implements XODiscoveryParentUISideEffect {
        private final XODiscoveryRootArgs value;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ NavArgsChanged m19278boximpl(XODiscoveryRootArgs xODiscoveryRootArgs) {
            return new NavArgsChanged(xODiscoveryRootArgs);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static XODiscoveryRootArgs m19279constructorimpl(XODiscoveryRootArgs value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19280equalsimpl(XODiscoveryRootArgs xODiscoveryRootArgs, Object obj) {
            return (obj instanceof NavArgsChanged) && Intrinsics.areEqual(xODiscoveryRootArgs, ((NavArgsChanged) obj).m19284unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19281equalsimpl0(XODiscoveryRootArgs xODiscoveryRootArgs, XODiscoveryRootArgs xODiscoveryRootArgs2) {
            return Intrinsics.areEqual(xODiscoveryRootArgs, xODiscoveryRootArgs2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19282hashCodeimpl(XODiscoveryRootArgs xODiscoveryRootArgs) {
            return xODiscoveryRootArgs.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19283toStringimpl(XODiscoveryRootArgs xODiscoveryRootArgs) {
            return "NavArgsChanged(value=" + xODiscoveryRootArgs + ")";
        }

        public boolean equals(Object obj) {
            return m19280equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m19282hashCodeimpl(this.value);
        }

        public String toString() {
            return m19283toStringimpl(this.value);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ XODiscoveryRootArgs m19284unboximpl() {
            return this.value;
        }

        private /* synthetic */ NavArgsChanged(XODiscoveryRootArgs xODiscoveryRootArgs) {
            this.value = xODiscoveryRootArgs;
        }

        public final XODiscoveryRootArgs getValue() {
            return this.value;
        }
    }
}
