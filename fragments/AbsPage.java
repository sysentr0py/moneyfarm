package com.moneyfarm.fragments;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPage.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/fragments/AbsPage;", "", "getFragment", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "noHistory", "", "clearStackAfterCompletion", "isFunctionNode", "skip", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface AbsPage {
    default boolean clearStackAfterCompletion() {
        return false;
    }

    AbsPagerFragment getFragment(AbsPagerWrapperFragment parent);

    default boolean isFunctionNode() {
        return false;
    }

    default boolean noHistory() {
        return false;
    }

    default boolean skip(AbsPagerWrapperFragment parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return false;
    }

    /* compiled from: AbsPage.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean noHistory(AbsPage absPage) {
            return AbsPage.super.noHistory();
        }

        @Deprecated
        public static boolean clearStackAfterCompletion(AbsPage absPage) {
            return AbsPage.super.clearStackAfterCompletion();
        }

        @Deprecated
        public static boolean isFunctionNode(AbsPage absPage) {
            return AbsPage.super.isFunctionNode();
        }

        @Deprecated
        public static boolean skip(AbsPage absPage, AbsPagerWrapperFragment parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return AbsPage.super.skip(parent);
        }
    }
}
