package com.moneyfarm.sections.certificates.shared.viewholders;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryGsTalkToConsultantBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.InfoMediumCard;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductTalkToConsultantViewBinding.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0017\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/certificates/shared/viewholders/ProductTalkToConsultantViewBinding;", "", "binding", "Lcom/moneyfarm/databinding/EntryGsTalkToConsultantBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsTalkToConsultantBinding;)V", "setCallback", "", "callback", "Lkotlin/Function0;", "createItem", "Lcom/moneyfarm/ui/InfoMediumCard$Item;", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "createItem-8oVXiN0", "(Ljava/lang/String;)Lcom/moneyfarm/ui/InfoMediumCard$Item;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductTalkToConsultantViewBinding {
    public static final int $stable = 8;
    private final EntryGsTalkToConsultantBinding binding;

    public ProductTalkToConsultantViewBinding(EntryGsTalkToConsultantBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        InfoMediumCard infoMediumCard = binding.productTalkToCard;
        infoMediumCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        infoMediumCard.setTitle(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13274getConsultantCardTitleGsJxLJQgU(), new MfSParam[0]));
        infoMediumCard.setSubtitle(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13268getConsultantCardSubtitleGsJxLJQgU(), new MfSParam[0]));
        infoMediumCard.setItems(CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{m18471createItem8oVXiN0(MfSSmithersKey.INSTANCE.m13254getConsultantCardPoints1GsJxLJQgU()), m18471createItem8oVXiN0(MfSSmithersKey.INSTANCE.m13259getConsultantCardPoints2GsJxLJQgU())}));
        infoMediumCard.setIllustration(R.drawable.ic_consultant);
    }

    public final void setCallback(final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.binding.productTalkToCard.setCta(new InfoMediumCard.CallToAction.Link(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13249getConsultantCardCtaGsJxLJQgU(), new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.shared.viewholders.ProductTalkToConsultantViewBinding$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        }, 2, null));
    }

    /* renamed from: createItem-8oVXiN0, reason: not valid java name */
    private final InfoMediumCard.Item m18471createItem8oVXiN0(String label) {
        return new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"))), com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveRegular, 0, isNotAttached.m4toTextrcJrKQc(label, new MfSParam[0]), null, 20, null);
    }
}
