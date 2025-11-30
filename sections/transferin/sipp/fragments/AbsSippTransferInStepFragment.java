package com.moneyfarm.sections.transferin.sipp.fragments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.fragments.AbsPage;
import com.moneyfarm.fragments.AbsPagerFragment;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsSippTransferInStepFragment.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u0006\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/AbsSippTransferInStepFragment;", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "<init>", "()V", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "getParent", "()Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "setParent", "(Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;)V", "Lcom/moneyfarm/fragments/AbsPagerFragment$IPagerFragmentParent;", "getTitle", "", "Page", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsSippTransferInStepFragment extends AbsPagerFragment {
    public static final int $stable = 8;
    protected AbsPagerWrapperFragment parent;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public final AbsPagerWrapperFragment getParent() {
        AbsPagerWrapperFragment absPagerWrapperFragment = this.parent;
        if (absPagerWrapperFragment != null) {
            return absPagerWrapperFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parent");
        return null;
    }

    /* renamed from: setParent, reason: collision with other method in class */
    protected final void m20953setParent(AbsPagerWrapperFragment absPagerWrapperFragment) {
        Intrinsics.checkNotNullParameter(absPagerWrapperFragment, "<set-?>");
        this.parent = absPagerWrapperFragment;
    }

    public final AbsPagerFragment setParent(AbsPagerWrapperFragment parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        m20953setParent(parent);
        return this;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public AbsPagerFragment.IPagerFragmentParent getParent() {
        return getParent();
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17551getTransferSippTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbsSippTransferInStepFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/AbsSippTransferInStepFragment$Page;", "Lcom/moneyfarm/fragments/AbsPage;", "", "<init>", "(Ljava/lang/String;I)V", "Session", "TermsAndConditions", "DocumentSignWarning", "Completed", "getFragment", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "noHistory", "", "clearStackAfterCompletion", "isFunctionNode", "skip", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Page implements AbsPage {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Page[] $VALUES;
        public static final Page Session = new Page("Session", 0);
        public static final Page TermsAndConditions = new Page("TermsAndConditions", 1);
        public static final Page DocumentSignWarning = new Page("DocumentSignWarning", 2);
        public static final Page Completed = new Page("Completed", 3);

        /* compiled from: AbsSippTransferInStepFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Page.values().length];
                try {
                    iArr[Page.Session.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Page.TermsAndConditions.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Page.DocumentSignWarning.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Page.Completed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Page[] $values() {
            return new Page[]{Session, TermsAndConditions, DocumentSignWarning, Completed};
        }

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean isFunctionNode() {
            return false;
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean noHistory() {
            return false;
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean skip(AbsPagerWrapperFragment parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return false;
        }

        private Page(String str, int i) {
        }

        static {
            Page[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public AbsPagerFragment getFragment(AbsPagerWrapperFragment parent) {
            SippTransferInListFragment newInstance;
            Intrinsics.checkNotNullParameter(parent, "parent");
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                newInstance = SippTransferInListFragment.INSTANCE.newInstance();
            } else if (i == 2) {
                newInstance = SippTransferInTermsFragment.INSTANCE.newInstance();
            } else if (i == 3) {
                newInstance = SippTransferInPhysicalSignaturesFragment.INSTANCE.newInstance();
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                newInstance = SippTransferInConfirmFragment.INSTANCE.newInstance();
            }
            return newInstance.setParent(parent);
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean clearStackAfterCompletion() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            return i == 2 || i == 3;
        }
    }
}
