package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.SelectionDetailedView;

/* loaded from: classes9.dex */
public final class UiComponentCellPhoneAppointmentBinding implements ViewBinding {
    public final SelectionDetailedView phoneAppointmentDayFri;
    public final SelectionDetailedView phoneAppointmentDayMon;
    public final View phoneAppointmentDayPlaceholder;
    public final SelectionDetailedView phoneAppointmentDayThu;
    public final SelectionDetailedView phoneAppointmentDayTue;
    public final SelectionDetailedView phoneAppointmentDayWed;
    public final HeaderSimple phoneAppointmentDaysHeader;
    public final LinkSimple phoneAppointmentNext;
    public final LinkSimple phoneAppointmentPrev;
    public final HeaderSimple phoneAppointmentTimeHeader;
    public final SelectionDetailedView phoneAppointmentTimeSlots;
    private final LinearLayout rootView;
    public final LinearLayout uiComponentCellPhoneAppointment;

    private UiComponentCellPhoneAppointmentBinding(LinearLayout linearLayout, SelectionDetailedView selectionDetailedView, SelectionDetailedView selectionDetailedView2, View view, SelectionDetailedView selectionDetailedView3, SelectionDetailedView selectionDetailedView4, SelectionDetailedView selectionDetailedView5, HeaderSimple headerSimple, LinkSimple linkSimple, LinkSimple linkSimple2, HeaderSimple headerSimple2, SelectionDetailedView selectionDetailedView6, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.phoneAppointmentDayFri = selectionDetailedView;
        this.phoneAppointmentDayMon = selectionDetailedView2;
        this.phoneAppointmentDayPlaceholder = view;
        this.phoneAppointmentDayThu = selectionDetailedView3;
        this.phoneAppointmentDayTue = selectionDetailedView4;
        this.phoneAppointmentDayWed = selectionDetailedView5;
        this.phoneAppointmentDaysHeader = headerSimple;
        this.phoneAppointmentNext = linkSimple;
        this.phoneAppointmentPrev = linkSimple2;
        this.phoneAppointmentTimeHeader = headerSimple2;
        this.phoneAppointmentTimeSlots = selectionDetailedView6;
        this.uiComponentCellPhoneAppointment = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentCellPhoneAppointmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentCellPhoneAppointmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_cell_phone_appointment, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentCellPhoneAppointmentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.phoneAppointmentDayFri;
        SelectionDetailedView selectionDetailedView = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
        if (selectionDetailedView != null) {
            i = R.id.phoneAppointmentDayMon;
            SelectionDetailedView selectionDetailedView2 = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
            if (selectionDetailedView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.phoneAppointmentDayPlaceholder))) != null) {
                i = R.id.phoneAppointmentDayThu;
                SelectionDetailedView selectionDetailedView3 = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
                if (selectionDetailedView3 != null) {
                    i = R.id.phoneAppointmentDayTue;
                    SelectionDetailedView selectionDetailedView4 = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
                    if (selectionDetailedView4 != null) {
                        i = R.id.phoneAppointmentDayWed;
                        SelectionDetailedView selectionDetailedView5 = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
                        if (selectionDetailedView5 != null) {
                            i = R.id.phoneAppointmentDaysHeader;
                            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                            if (headerSimple != null) {
                                i = R.id.phoneAppointmentNext;
                                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                if (linkSimple != null) {
                                    i = R.id.phoneAppointmentPrev;
                                    LinkSimple linkSimple2 = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                    if (linkSimple2 != null) {
                                        i = R.id.phoneAppointmentTimeHeader;
                                        HeaderSimple headerSimple2 = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                                        if (headerSimple2 != null) {
                                            i = R.id.phoneAppointmentTimeSlots;
                                            SelectionDetailedView selectionDetailedView6 = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
                                            if (selectionDetailedView6 != null) {
                                                LinearLayout linearLayout = (LinearLayout) view;
                                                return new UiComponentCellPhoneAppointmentBinding(linearLayout, selectionDetailedView, selectionDetailedView2, findChildViewById, selectionDetailedView3, selectionDetailedView4, selectionDetailedView5, headerSimple, linkSimple, linkSimple2, headerSimple2, selectionDetailedView6, linearLayout);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
