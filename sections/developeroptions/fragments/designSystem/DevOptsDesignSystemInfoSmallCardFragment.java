package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemInfoSmallCardFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemInfoSmallCardFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemInfoSmallCardFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemInfoSmallCard;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$feedback(LinearLayout linearLayout, String str) {
        Toast.makeText(linearLayout.getContext(), str, 0).show();
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(final LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "InfoSmallCard Surface - Link CTA");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InfoSmallCard infoSmallCard = new InfoSmallCard(context, null, 0, 6, null);
        infoSmallCard.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard.setTitle("Card Title");
        infoSmallCard.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        InfoSmallCard.setLinkCTA$default(infoSmallCard, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit = Unit.INSTANCE;
        addContent(parent, infoSmallCard);
        addTitle(parent, "InfoSmallCard Surface - Button CTA");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        InfoSmallCard infoSmallCard2 = new InfoSmallCard(context2, null, 0, 6, null);
        infoSmallCard2.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard2.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard2.setTitle("Card Title");
        infoSmallCard2.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard2.setButtonCTA("Main action", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Main action click");
            }
        });
        infoSmallCard2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, infoSmallCard2);
        addTitle(parent, "InfoSmallCard Tertiary - Link CTA");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        InfoSmallCard infoSmallCard3 = new InfoSmallCard(context3, null, 0, 6, null);
        infoSmallCard3.setStyle(InfoSmallCard.Style.Tertiary);
        infoSmallCard3.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard3.setTitle("Card Title");
        infoSmallCard3.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        InfoSmallCard.setLinkCTA$default(infoSmallCard3, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard3.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, infoSmallCard3);
        addTitle(parent, "InfoSmallCard Tertiary - Button CTA");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        InfoSmallCard infoSmallCard4 = new InfoSmallCard(context4, null, 0, 6, null);
        infoSmallCard4.setStyle(InfoSmallCard.Style.Tertiary);
        infoSmallCard4.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard4.setTitle("Card Title");
        infoSmallCard4.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard4.setButtonCTA("Main action", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Main action click");
            }
        });
        infoSmallCard4.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, infoSmallCard4);
        addTitle(parent, "InfoSmallCard - No CTA");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        InfoSmallCard infoSmallCard5 = new InfoSmallCard(context5, null, 0, 6, null);
        infoSmallCard5.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard5.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard5.setTitle("Card Title");
        infoSmallCard5.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard5.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, infoSmallCard5);
        addTitle(parent, "InfoSmallCard - Link CTA - No illustration");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        InfoSmallCard infoSmallCard6 = new InfoSmallCard(context6, null, 0, 6, null);
        infoSmallCard6.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard6.setTitle("Card Title");
        infoSmallCard6.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        InfoSmallCard.setLinkCTA$default(infoSmallCard6, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard6.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, infoSmallCard6);
        addTitle(parent, "InfoSmallCard - Button CTA - No illustration");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        InfoSmallCard infoSmallCard7 = new InfoSmallCard(context7, null, 0, 6, null);
        infoSmallCard7.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard7.setTitle("Card Title");
        infoSmallCard7.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard7.setButtonCTA("Main action", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Main action click");
            }
        });
        infoSmallCard7.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, infoSmallCard7);
        addTitle(parent, "InfoSmallCard - No CTA - No illustration");
        Context context8 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        InfoSmallCard infoSmallCard8 = new InfoSmallCard(context8, null, 0, 6, null);
        infoSmallCard8.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard8.setTitle("Card Title");
        infoSmallCard8.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard8.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit8 = Unit.INSTANCE;
        addContent(parent, infoSmallCard8);
        addTitle(parent, "InfoSmallCard - Link CTA - No title");
        Context context9 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        InfoSmallCard infoSmallCard9 = new InfoSmallCard(context9, null, 0, 6, null);
        infoSmallCard9.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard9.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard9.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        InfoSmallCard.setLinkCTA$default(infoSmallCard9, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard9.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit9 = Unit.INSTANCE;
        addContent(parent, infoSmallCard9);
        addTitle(parent, "InfoSmallCard - Link CTA - No illustration - No title");
        Context context10 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        InfoSmallCard infoSmallCard10 = new InfoSmallCard(context10, null, 0, 6, null);
        infoSmallCard10.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard10.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        InfoSmallCard.setLinkCTA$default(infoSmallCard10, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard10.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit10 = Unit.INSTANCE;
        addContent(parent, infoSmallCard10);
        addTitle(parent, "InfoSmallCard - Button CTA - No illustration - No title");
        Context context11 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
        InfoSmallCard infoSmallCard11 = new InfoSmallCard(context11, null, 0, 6, null);
        infoSmallCard11.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard11.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard11.setButtonCTA("Main action", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Main action click");
            }
        });
        infoSmallCard11.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit11 = Unit.INSTANCE;
        addContent(parent, infoSmallCard11);
        addTitle(parent, "InfoSmallCard - No CTA - No illustration - No title");
        Context context12 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
        InfoSmallCard infoSmallCard12 = new InfoSmallCard(context12, null, 0, 6, null);
        infoSmallCard12.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard12.setText(DSExtensionsKt.LOREM_IPSUM_SHORT);
        infoSmallCard12.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit12 = Unit.INSTANCE;
        addContent(parent, infoSmallCard12);
        addTitle(parent, "InfoSmallCard - Link CTA - No text");
        Context context13 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
        InfoSmallCard infoSmallCard13 = new InfoSmallCard(context13, null, 0, 6, null);
        infoSmallCard13.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard13.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard13.setTitle("Card Title");
        InfoSmallCard.setLinkCTA$default(infoSmallCard13, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard13.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit13 = Unit.INSTANCE;
        addContent(parent, infoSmallCard13);
        addTitle(parent, "InfoSmallCard - Link CTA - No illustration - No text");
        Context context14 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
        InfoSmallCard infoSmallCard14 = new InfoSmallCard(context14, null, 0, 6, null);
        infoSmallCard14.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard14.setTitle("Card Title");
        InfoSmallCard.setLinkCTA$default(infoSmallCard14, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard14.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit14 = Unit.INSTANCE;
        addContent(parent, infoSmallCard14);
        addTitle(parent, "InfoSmallCard - Button CTA - No illustration - No text");
        Context context15 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
        InfoSmallCard infoSmallCard15 = new InfoSmallCard(context15, null, 0, 6, null);
        infoSmallCard15.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard15.setTitle("Card Title");
        infoSmallCard15.setButtonCTA("Main action", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Main action click");
            }
        });
        infoSmallCard15.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit15 = Unit.INSTANCE;
        addContent(parent, infoSmallCard15);
        addTitle(parent, "InfoSmallCard - No CTA - No illustration - No text");
        Context context16 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
        InfoSmallCard infoSmallCard16 = new InfoSmallCard(context16, null, 0, 6, null);
        infoSmallCard16.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard16.setTitle("Card Title");
        infoSmallCard16.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit16 = Unit.INSTANCE;
        addContent(parent, infoSmallCard16);
        addTitle(parent, "InfoSmallCard - Link CTA - No title - No text");
        Context context17 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context17, "getContext(...)");
        InfoSmallCard infoSmallCard17 = new InfoSmallCard(context17, null, 0, 6, null);
        infoSmallCard17.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard17.setIllustration(R.drawable.ic_signpost_advisor);
        InfoSmallCard.setLinkCTA$default(infoSmallCard17, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard17.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit17 = Unit.INSTANCE;
        addContent(parent, infoSmallCard17);
        addTitle(parent, "InfoSmallCard - Link CTA - No illustration - No title - No text");
        Context context18 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context18, "getContext(...)");
        InfoSmallCard infoSmallCard18 = new InfoSmallCard(context18, null, 0, 6, null);
        infoSmallCard18.setStyle(InfoSmallCard.Style.Surface);
        InfoSmallCard.setLinkCTA$default(infoSmallCard18, "Learn more", null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Learn more click");
            }
        }, 6, null);
        infoSmallCard18.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit18 = Unit.INSTANCE;
        addContent(parent, infoSmallCard18);
        addTitle(parent, "InfoSmallCard - Button CTA - No illustration - No title - No text");
        Context context19 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context19, "getContext(...)");
        InfoSmallCard infoSmallCard19 = new InfoSmallCard(context19, null, 0, 6, null);
        infoSmallCard19.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard19.setButtonCTA("Main action", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Main action click");
            }
        });
        infoSmallCard19.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit19 = Unit.INSTANCE;
        addContent(parent, infoSmallCard19);
        addTitle(parent, "InfoSmallCard - No CTA - No illustration - No title - No text");
        Context context20 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context20, "getContext(...)");
        InfoSmallCard infoSmallCard20 = new InfoSmallCard(context20, null, 0, 6, null);
        infoSmallCard20.setStyle(InfoSmallCard.Style.Surface);
        infoSmallCard20.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoSmallCardFragment.setup$feedback(parent, "Card click");
            }
        });
        Unit unit20 = Unit.INSTANCE;
        addContent(parent, infoSmallCard20);
    }
}
