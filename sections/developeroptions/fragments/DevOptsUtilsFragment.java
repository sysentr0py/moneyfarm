package com.moneyfarm.sections.developeroptions.fragments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DevOptsUtilsFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsUtilsFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsUtilsFragment$UtilsEntry;", "<init>", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "()[Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsUtilsFragment$UtilsEntry;", "UtilsEntry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsUtilsFragment extends DevOptsAbsSubSectionFragment<UtilsEntry> {
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DevOptsUtilsFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsUtilsFragment$UtilsEntry;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$Entry;", "", "<init>", "(Ljava/lang/String;I)V", "BandyerParams", "FcmToken", "GuestID", "OpenAuthenticatedWebView", "SharedPreferences", "WizardSettings", "toMode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class UtilsEntry implements DevOptsAbsSubSectionFragment.Entry {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UtilsEntry[] $VALUES;
        public static final UtilsEntry BandyerParams = new UtilsEntry("BandyerParams", 0);
        public static final UtilsEntry FcmToken = new UtilsEntry("FcmToken", 1);
        public static final UtilsEntry GuestID = new UtilsEntry("GuestID", 2);
        public static final UtilsEntry OpenAuthenticatedWebView = new UtilsEntry("OpenAuthenticatedWebView", 3);
        public static final UtilsEntry SharedPreferences = new UtilsEntry("SharedPreferences", 4);
        public static final UtilsEntry WizardSettings = new UtilsEntry("WizardSettings", 5);

        /* compiled from: DevOptsUtilsFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[UtilsEntry.values().length];
                try {
                    iArr[UtilsEntry.BandyerParams.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UtilsEntry.FcmToken.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[UtilsEntry.GuestID.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[UtilsEntry.OpenAuthenticatedWebView.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[UtilsEntry.SharedPreferences.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[UtilsEntry.WizardSettings.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ UtilsEntry[] $values() {
            return new UtilsEntry[]{BandyerParams, FcmToken, GuestID, OpenAuthenticatedWebView, SharedPreferences, WizardSettings};
        }

        public static EnumEntries<UtilsEntry> getEntries() {
            return $ENTRIES;
        }

        public static UtilsEntry valueOf(String str) {
            return (UtilsEntry) Enum.valueOf(UtilsEntry.class, str);
        }

        public static UtilsEntry[] values() {
            return (UtilsEntry[]) $VALUES.clone();
        }

        private UtilsEntry(String str, int i) {
        }

        static {
            UtilsEntry[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        @Override // com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment.Entry
        public DeveloperOptionsActivity.Mode toMode() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return DeveloperOptionsActivity.Mode.BandyerParams;
                case 2:
                    return DeveloperOptionsActivity.Mode.FcmToken;
                case 3:
                    return DeveloperOptionsActivity.Mode.GuestID;
                case 4:
                    return DeveloperOptionsActivity.Mode.OpenAuthenticatedWebView;
                case 5:
                    return DeveloperOptionsActivity.Mode.SharedPreferences;
                case 6:
                    return DeveloperOptionsActivity.Mode.WizardSettings;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment
    public UtilsEntry[] entries() {
        return UtilsEntry.values();
    }
}
