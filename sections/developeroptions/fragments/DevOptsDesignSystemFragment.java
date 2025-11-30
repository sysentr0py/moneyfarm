package com.moneyfarm.sections.developeroptions.fragments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DevOptsDesignSystemFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsDesignSystemFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsDesignSystemFragment$DesignSystemEntry;", "<init>", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "()[Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsDesignSystemFragment$DesignSystemEntry;", "DesignSystemEntry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemFragment extends DevOptsAbsSubSectionFragment<DesignSystemEntry> {
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DevOptsDesignSystemFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsDesignSystemFragment$DesignSystemEntry;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$Entry;", "", "<init>", "(Ljava/lang/String;I)V", "Alert", "BorderedList", "Bubble", "DetailedCard", "FaqList", "FeatureList", "InfoBar", "Infobox", "InfoSmallCard", "Markdown", "MarkdownAssets", "MediumCard", "MfChipGroup", "MiniCard", "Page", "Progress", "Segment", "SelectionOption", "StickyCTAs", "StorySlider", "Table", "TabView", "Tag", "HugeIcons", "toMode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DesignSystemEntry implements DevOptsAbsSubSectionFragment.Entry {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DesignSystemEntry[] $VALUES;
        public static final DesignSystemEntry Alert = new DesignSystemEntry("Alert", 0);
        public static final DesignSystemEntry BorderedList = new DesignSystemEntry("BorderedList", 1);
        public static final DesignSystemEntry Bubble = new DesignSystemEntry("Bubble", 2);
        public static final DesignSystemEntry DetailedCard = new DesignSystemEntry("DetailedCard", 3);
        public static final DesignSystemEntry FaqList = new DesignSystemEntry("FaqList", 4);
        public static final DesignSystemEntry FeatureList = new DesignSystemEntry("FeatureList", 5);
        public static final DesignSystemEntry InfoBar = new DesignSystemEntry("InfoBar", 6);
        public static final DesignSystemEntry Infobox = new DesignSystemEntry("Infobox", 7);
        public static final DesignSystemEntry InfoSmallCard = new DesignSystemEntry("InfoSmallCard", 8);
        public static final DesignSystemEntry Markdown = new DesignSystemEntry("Markdown", 9);
        public static final DesignSystemEntry MarkdownAssets = new DesignSystemEntry("MarkdownAssets", 10);
        public static final DesignSystemEntry MediumCard = new DesignSystemEntry("MediumCard", 11);
        public static final DesignSystemEntry MfChipGroup = new DesignSystemEntry("MfChipGroup", 12);
        public static final DesignSystemEntry MiniCard = new DesignSystemEntry("MiniCard", 13);
        public static final DesignSystemEntry Page = new DesignSystemEntry("Page", 14);
        public static final DesignSystemEntry Progress = new DesignSystemEntry("Progress", 15);
        public static final DesignSystemEntry Segment = new DesignSystemEntry("Segment", 16);
        public static final DesignSystemEntry SelectionOption = new DesignSystemEntry("SelectionOption", 17);
        public static final DesignSystemEntry StickyCTAs = new DesignSystemEntry("StickyCTAs", 18);
        public static final DesignSystemEntry StorySlider = new DesignSystemEntry("StorySlider", 19);
        public static final DesignSystemEntry Table = new DesignSystemEntry("Table", 20);
        public static final DesignSystemEntry TabView = new DesignSystemEntry("TabView", 21);
        public static final DesignSystemEntry Tag = new DesignSystemEntry("Tag", 22);
        public static final DesignSystemEntry HugeIcons = new DesignSystemEntry("HugeIcons", 23);

        /* compiled from: DevOptsDesignSystemFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DesignSystemEntry.values().length];
                try {
                    iArr[DesignSystemEntry.Alert.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DesignSystemEntry.BorderedList.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DesignSystemEntry.Bubble.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DesignSystemEntry.DetailedCard.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DesignSystemEntry.FaqList.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DesignSystemEntry.FeatureList.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DesignSystemEntry.InfoBar.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[DesignSystemEntry.Infobox.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[DesignSystemEntry.InfoSmallCard.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[DesignSystemEntry.Page.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[DesignSystemEntry.Progress.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[DesignSystemEntry.Markdown.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[DesignSystemEntry.MarkdownAssets.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[DesignSystemEntry.MediumCard.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[DesignSystemEntry.MfChipGroup.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[DesignSystemEntry.MiniCard.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[DesignSystemEntry.Segment.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[DesignSystemEntry.SelectionOption.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[DesignSystemEntry.StickyCTAs.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[DesignSystemEntry.StorySlider.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[DesignSystemEntry.Table.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[DesignSystemEntry.TabView.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[DesignSystemEntry.Tag.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[DesignSystemEntry.HugeIcons.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ DesignSystemEntry[] $values() {
            return new DesignSystemEntry[]{Alert, BorderedList, Bubble, DetailedCard, FaqList, FeatureList, InfoBar, Infobox, InfoSmallCard, Markdown, MarkdownAssets, MediumCard, MfChipGroup, MiniCard, Page, Progress, Segment, SelectionOption, StickyCTAs, StorySlider, Table, TabView, Tag, HugeIcons};
        }

        public static EnumEntries<DesignSystemEntry> getEntries() {
            return $ENTRIES;
        }

        public static DesignSystemEntry valueOf(String str) {
            return (DesignSystemEntry) Enum.valueOf(DesignSystemEntry.class, str);
        }

        public static DesignSystemEntry[] values() {
            return (DesignSystemEntry[]) $VALUES.clone();
        }

        private DesignSystemEntry(String str, int i) {
        }

        static {
            DesignSystemEntry[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        @Override // com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment.Entry
        public DeveloperOptionsActivity.Mode toMode() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return DeveloperOptionsActivity.Mode.DesignSystemAlert;
                case 2:
                    return DeveloperOptionsActivity.Mode.DesignSystemBorderedList;
                case 3:
                    return DeveloperOptionsActivity.Mode.DesignSystemBubble;
                case 4:
                    return DeveloperOptionsActivity.Mode.DesignSystemDetailedCard;
                case 5:
                    return DeveloperOptionsActivity.Mode.DesignSystemFaqList;
                case 6:
                    return DeveloperOptionsActivity.Mode.DesignSystemFeatureList;
                case 7:
                    return DeveloperOptionsActivity.Mode.DesignSystemInfoBar;
                case 8:
                    return DeveloperOptionsActivity.Mode.DesignSystemInfoBox;
                case 9:
                    return DeveloperOptionsActivity.Mode.DesignSystemInfoSmallCard;
                case 10:
                    return DeveloperOptionsActivity.Mode.DesignSystemPage;
                case 11:
                    return DeveloperOptionsActivity.Mode.DesignSystemProgress;
                case 12:
                    return DeveloperOptionsActivity.Mode.DesignSystemMarkdown;
                case 13:
                    return DeveloperOptionsActivity.Mode.DesignSystemMarkdownAssets;
                case 14:
                    return DeveloperOptionsActivity.Mode.DesignSystemMediumCard;
                case 15:
                    return DeveloperOptionsActivity.Mode.DesignSystemMfChipGroup;
                case 16:
                    return DeveloperOptionsActivity.Mode.DesignSystemMiniCard;
                case 17:
                    return DeveloperOptionsActivity.Mode.DesignSystemSegment;
                case 18:
                    return DeveloperOptionsActivity.Mode.DesignSystemSelectionOption;
                case 19:
                    return DeveloperOptionsActivity.Mode.DesignSystemStickyCTAs;
                case 20:
                    return DeveloperOptionsActivity.Mode.DesignSystemStorySlider;
                case 21:
                    return DeveloperOptionsActivity.Mode.DesignSystemTable;
                case 22:
                    return DeveloperOptionsActivity.Mode.DesignSystemTabView;
                case 23:
                    return DeveloperOptionsActivity.Mode.DesignSystemTag;
                case 24:
                    return DeveloperOptionsActivity.Mode.DesignSystemHugeIcons;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment
    public DesignSystemEntry[] entries() {
        return (DesignSystemEntry[]) DesignSystemEntry.getEntries().toArray(new DesignSystemEntry[0]);
    }
}
