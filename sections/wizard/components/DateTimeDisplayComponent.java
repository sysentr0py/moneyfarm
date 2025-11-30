package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDateTimeDisplay;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import com.moneyfarm.ui.common.ContentCard;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: DateTimeDisplayComponent.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/DateTimeDisplayComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mCard", "Lcom/moneyfarm/ui/common/ContentCard;", "mInfoCTA", "Lcom/moneyfarm/ds/components/LinkSimple;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DateTimeDisplayComponent extends AbsComponent {
    public static final int $stable = 8;
    private final ContentCard mCard;
    private final LinkSimple mInfoCTA;

    /* compiled from: DateTimeDisplayComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VMDateTimeDisplay.AppointmentType.values().length];
            try {
                iArr[VMDateTimeDisplay.AppointmentType.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VMDateTimeDisplay.AppointmentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DateTimeDisplayComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DateTimeDisplayComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r4, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContentCard contentCard = new ContentCard(context);
        this.mCard = contentCard;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LinkSimple linkSimple = new LinkSimple(context2);
        this.mInfoCTA = linkSimple;
        this.itemView.setId(R.id.wizard_date_time_display_component);
        binding.contentWrapper.addView(contentCard);
        binding.contentWrapper.addView(linkSimple);
        LinkSimple linkSimple2 = linkSimple;
        ViewGroup.LayoutParams layoutParams = linkSimple2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        LinearLayout.LayoutParams layoutParams3 = layoutParams2;
        layoutParams3.height = -2;
        layoutParams3.width = -2;
        linkSimple2.setLayoutParams(layoutParams2);
        int i = R.dimen.CommonMargin16;
        isNotAttached.setPaddingRes(linkSimple, Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i));
        contentCard.setContentPadding(Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin12));
        ContentCard.setContentDivider$default(contentCard, null, 0, 3, null);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMDateTimeDisplay) {
            ContentCard contentCard = this.mCard;
            Context context = this.mCard.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SelectionDetailedView selectionDetailedView = new SelectionDetailedView(context, null, 0, 6, null);
            selectionDetailedView.setStyle(SelectionBaseView.Style.Transparent);
            SelectionBaseView.setUniconsIconWithRoundBG$default(selectionDetailedView, HugeIcons.INSTANCE.getIcon("calendar-03"), 0, 0, 0, 0, 48, 30, null);
            VMDateTimeDisplay vMDateTimeDisplay = (VMDateTimeDisplay) component;
            SelectionDetailedView.setHeader$default(selectionDetailedView, vMDateTimeDisplay.getWhenTitle(), null, false, 6, null);
            SelectionDetailedView.setText$default(selectionDetailedView, vMDateTimeDisplay.getWhenText(), null, null, 6, null);
            contentCard.addContent(selectionDetailedView);
            ContentCard contentCard2 = this.mCard;
            Context context2 = this.mCard.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SelectionDetailedView selectionDetailedView2 = new SelectionDetailedView(context2, null, 0, 6, null);
            selectionDetailedView2.setStyle(SelectionBaseView.Style.Transparent);
            int i = WhenMappings.$EnumSwitchMapping$0[vMDateTimeDisplay.getType().ordinal()];
            if (i == 1) {
                SelectionBaseView.setUniconsIconWithRoundBG$default(selectionDetailedView2, HugeIcons.INSTANCE.getIcon("call-02"), 0, 0, 0, 0, 48, 30, null);
                SelectionDetailedView.setHeader$default(selectionDetailedView2, vMDateTimeDisplay.getHowTitle(), null, false, 6, null);
                SelectionDetailedView.setText$default(selectionDetailedView2, vMDateTimeDisplay.getTypePhone() + StringUtils.LF + vMDateTimeDisplay.getPhoneNumber(), null, null, 6, null);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                SelectionBaseView.setUniconsIconWithRoundBG$default(selectionDetailedView2, HugeIcons.INSTANCE.getIcon("video-01"), 0, 0, 0, 0, 48, 30, null);
                SelectionDetailedView.setHeader$default(selectionDetailedView2, vMDateTimeDisplay.getHowTitle(), null, false, 6, null);
                SelectionDetailedView.setText$default(selectionDetailedView2, vMDateTimeDisplay.getTypeVideo(), null, null, 6, null);
            }
            contentCard2.addContent(selectionDetailedView2);
            final LinkSimple linkSimple = this.mInfoCTA;
            linkSimple.setText(vMDateTimeDisplay.getInfoCtaOpen());
            LinkSimple.setIcon$default(linkSimple, null, HugeIcons.INSTANCE.getIcon("information-circle"), 20, 0, 9, null);
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.DateTimeDisplayComponent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DateTimeDisplayComponent.setupComponent$lambda$10$lambda$9(DateTimeDisplayComponent.this, linkSimple, component, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$10$lambda$9(DateTimeDisplayComponent dateTimeDisplayComponent, LinkSimple linkSimple, VMComponent vMComponent, View view) {
        final BottomSheetDialog showEmpty = new BottomSheetDialog().showEmpty(dateTimeDisplayComponent.getParent().getPageFragmentManager());
        LinearLayout linearLayout = new LinearLayout(linkSimple.getContext());
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = linearLayout;
        isNotAttached.setPaddingRes$default(linearLayout2, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), null, 10, null);
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimpleMarkdown headerSimpleMarkdown = new HeaderSimpleMarkdown(context, null, 0, 6, null);
        linearLayout.addView(headerSimpleMarkdown);
        int i = R.dimen.CommonMargin16;
        headerSimpleMarkdown.setPaddingRes(Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i));
        HeaderSimpleMarkdown headerSimpleMarkdown2 = headerSimpleMarkdown;
        VMDateTimeDisplay vMDateTimeDisplay = (VMDateTimeDisplay) vMComponent;
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown2, vMDateTimeDisplay.getInfoMarkdown(), 0, null, 6, null);
        Context context2 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context2, null, 0, 6, null);
        linearLayout.addView(buttonSimple);
        int i2 = R.dimen.CommonMargin16;
        int i3 = R.dimen.CommonMargin16;
        buttonSimple.setMarginRes(Integer.valueOf(i2), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(i3), Integer.valueOf(R.dimen.CommonMargin24));
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, vMDateTimeDisplay.getInfoCtaClose(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.DateTimeDisplayComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        });
        showEmpty.setCustomView(linearLayout2, Integer.valueOf(R.dimen.CommonMargin0));
    }
}
